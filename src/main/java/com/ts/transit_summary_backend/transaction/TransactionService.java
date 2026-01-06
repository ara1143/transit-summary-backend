package com.ts.transit_summary_backend.transaction;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class TransactionService {
    private final TransactionRepository transactionRepository;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> getTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsFromServiceProvider(String serviceProvider) {
        return transactionRepository.findAll().stream()
                .filter(transaction -> serviceProvider.equals(transaction.getService_provider()))
                .collect(Collectors.toList());
    }

    public List<Counter> getCountersFromServiceProvider() {
        return transactionRepository.findCounterByServiceProvider();
    }

    public List<Counter> getCountersFromStoppages() {
        return transactionRepository.findCounterByStoppage().stream()
                .limit(5)
                .collect(Collectors.toList());
    }

    public List<Counter> getCountersFromTransactionTypes() {
        return transactionRepository.findCounterByTransactionType();
    }

    public List<Counter> getCountersFromNegativeBalance() {
        return transactionRepository.findCounterByNegativeBalance();
    }

    public Transaction addTransaction(Transaction transaction) {
        transactionRepository.save(transaction);
        return transaction; //to see what was saved
    }

    public Transaction updateTransaction(Transaction updatedTransaction) {
        Optional<Transaction> existingTransaction = transactionRepository.findBySeq(updatedTransaction.getSeq());

        if(existingTransaction.isPresent()) {
            Transaction transactionToUpdate = existingTransaction.get();
            transactionToUpdate.setSeq(updatedTransaction.getSeq());
            transactionToUpdate.setFile_uploaded_num(updatedTransaction.getFile_uploaded_num());
            transactionToUpdate.setService_provider(updatedTransaction.getService_provider());
            transactionToUpdate.setLocation(updatedTransaction.getLocation());
            transactionToUpdate.setTransaction_type(updatedTransaction.getTransaction_type());
            transactionToUpdate.setService_class(updatedTransaction.getService_class());
            transactionToUpdate.setDiscount_sum(updatedTransaction.getDiscount_sum());
            transactionToUpdate.setAmount(updatedTransaction.getAmount());
            transactionToUpdate.setBalance(updatedTransaction.getBalance());
            transactionRepository.save(transactionToUpdate);
            return transactionToUpdate;
        }

        return null;
    }

    @Transactional
    public void deleteTransaction(Integer transactionSeq) {
        transactionRepository.deleteBySeq(transactionSeq);
    }

    public Integer uploadTransactions(MultipartFile file) throws IOException {
        List<Transaction> transactions = parseCsv(file);
        transactionRepository.saveAll(transactions);
        return transactions.size();
    }

    //later set up rest API to be able to handle exceptions
    private List<Transaction> parseCsv(MultipartFile file) throws IOException {
        try (Reader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            //strategy: used to only read the columns from CSV that you want
            //CSV Representation: class for objects holding only the info we want from the CSV
            HeaderColumnNameMappingStrategy<TransactionCsvRepresentation> strategy =
                    new HeaderColumnNameMappingStrategy<>();
            strategy.setType(TransactionCsvRepresentation.class);
            CsvToBean<TransactionCsvRepresentation> csvToBean =
                    new CsvToBeanBuilder<TransactionCsvRepresentation>(reader)
                            .withMappingStrategy(strategy)
                            .withIgnoreEmptyLine(true)
                            .withIgnoreLeadingWhiteSpace(true)
                            .build();
            return csvToBean.parse()
                    .stream()
                    .map(csvLine -> Transaction.builder()
                            .seq(csvLine.getSeq())
                            //** IMPORTANT: The next line will be removed after Login and Spring Security is set up
                            .file_uploaded_num(csvLine.getSeq())
                            .service_provider(csvLine.getService_provider())
                            .location(csvLine.getLocation())
                            .transaction_type(csvLine.getTransaction_type())
                            .service_class(csvLine.getService_class())
                            .discount_sum(csvLine.getDiscount_sum())
                            .amount(csvLine.getAmount())
                            .balance(csvLine.getBalance())
                            .build()
                    )
                    .collect(Collectors.toList());

        }
    }
}
