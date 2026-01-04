package com.ts.transit_summary_backend.transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    void deleteBySeq(Integer transactionSeq);

    //optional used in case transaction can't be found by transactionSeq in repo, bc it doesn't exist
    Optional<Transaction> findBySeq(Integer transactionSeq);

    @Query("select new com.ts.transit_summary_backend.transaction.Counter(t.service_provider, COUNT(t.seq))" + "from Transaction as t group by t.service_provider order by COUNT(t.seq) desc")
    List<Counter> findCounterByServiceProvider();
    /*
    @Query("select t.location, COUNT(t.service_provider) from Transaction as t where t.transaction_type = 'TRANSFER' and t.service_provider = 'Toronto Transit Commission' group by t.service_provider order by COUNT(t.service_provider) desc")
    List<Counter> findCounterByTTCFreeTransfer();

    @Query("select t.location, COUNT(t.service_provider) from Transaction as t where t.transaction_type == 'TRANSFER' group by t.service_provider order by COUNT(t.service_provider) desc")
    List<Counter> findCounterByFreeTransfer();*/


}
