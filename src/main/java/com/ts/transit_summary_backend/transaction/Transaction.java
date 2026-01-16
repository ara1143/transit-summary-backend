package com.ts.transit_summary_backend.transaction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;

//at about 2:23:00 in jwt video, he recaps what has been built
//Builder is a design patter
@Builder
@Entity
@Table(name="transactions")
public class Transaction {

    // ** omitting date data for now

    @Id
    @Column(name = "seq_number", unique = true)
    private Integer seq;
    // ** want primary id to be a combination of seq and file_uploaded_num
    //however, must wait till can confirm if frontend links will backend before doing this
    //after that, will adjust and create TransactionKey class which I will use here with @EmbeddedId ?
    // in TransactionKey class if I redefine equals do I need to redefine hashCode as well?
    // will also need to update repository header to be <Transaction, TransactionKey> OR MAYBE NOT???
    // will need to update crud operations and all functions in service class accordingly
    // ex: delete should use both parts of id

    private Integer file_uploaded_num;
    private String service_provider;
    // ** future notes:
    //might make location as a Stoppage object type
    //note: sometimes presto refill location name is different from stoppages
    // therefore, maybe keep location as string
    // then filter stoppages using location when using later on
    private String location;
    private String transaction_type;
    private String service_class;
    private Double discount_sum;
    private Double amount;
    private Double balance;

    public Transaction() {
    }

    public Transaction(Integer seq, Integer file_uploaded_num, String service_provider, String location, String transaction_type, String service_class, Double discount_sum, Double amount, Double balance) {
        this.seq = seq;
        this.file_uploaded_num = file_uploaded_num;
        this.service_provider = service_provider;
        this.location = location;
        this.transaction_type = transaction_type;
        this.service_class = service_class;
        this.discount_sum = discount_sum;
        this.amount = amount;
        this.balance = balance;
    }

    public Integer getSeq() {
        return seq;
    }

    public void setSeq(Integer seq) {
        this.seq = seq;
    }

    public Integer getFile_uploaded_num() {
        return file_uploaded_num;
    }

    public void setFile_uploaded_num(Integer file_uploaded_num) {
        this.file_uploaded_num = file_uploaded_num;
    }

    public String getService_provider() {
        return service_provider;
    }

    public void setService_provider(String service_provider) {
        this.service_provider = service_provider;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTransaction_type() {
        return transaction_type;
    }

    public void setTransaction_type(String transaction_type) {
        this.transaction_type = transaction_type;
    }

    public String getService_class() {
        return service_class;
    }

    public void setService_class(String service_class) {
        this.service_class = service_class;
    }

    public Double getDiscount_sum() {
        return discount_sum;
    }

    public void setDiscount_sum(Double discount_sum) {
        this.discount_sum = discount_sum;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
