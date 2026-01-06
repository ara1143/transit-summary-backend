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

    //JPQL used
    @Query("SELECT new com.ts.transit_summary_backend.transaction.Counter(t.service_provider, COUNT(t.seq))" + "FROM Transaction as t GROUP BY t.service_provider ORDER BY COUNT(t.seq) DESC")
    List<Counter> findCounterByServiceProvider();
    /*
    * top 5 most frequented stops
    * number of times you paid and number of times you got a free transfer
    * number of times you got a discount
    * number of times balance below 0
    * total amount you paid with taps
    * for ttc: number of times you tapped on bus vs train (This might be inaccurate till i get bus and train data*/

    //More things like separating stoppage counts based on service provider and if the stop is for train, bus or streetcar
    // could become possible if I add tables in database of Service Providers, their associated modes of transport, the stoppages
    @Query("SELECT new com.ts.transit_summary_backend.transaction.Counter(t.location, COUNT(t.seq))" + "FROM Transaction as t GROUP BY t.location ORDER BY COUNT(t.seq) DESC")
    List<Counter> findCounterByStoppage();

    // transferring from Go to TTC within free transfer time frame still describes transaction type as Fare Payment, even though no additional amount is paid
    // so worth looking into to see if Transfer is only a valid value for TTC transaction types
    @Query("SELECT new com.ts.transit_summary_backend.transaction.Counter(t.transaction_type, COUNT(t.seq))" + "FROM Transaction as t GROUP BY t.transaction_type ORDER BY COUNT(t.seq) DESC")
    List<Counter> findCounterByTransactionType();

    // The following query to get total amount paid through taps requires Counter Class to change field Total from Integer to Double, and changing the associated functions and any calls to them
    //@Query("SELECT new com.ts.transit_summary_backend.transaction.Counter(t.transaction_type, SUM(t.amount))"+ "FROM Transaction as t WHERE t.transaction_type = 'Fare Payment' GROUP BY t.transaction_type")
    //List<Counter> findCounterByFarePayment();

    //comment out the below query if it causes problems
    @Query("SELECT new com.ts.transit_summary_backend.transaction.Counter(CASE WHEN t.balance < 0 THEN 'Negative Balance' END , COUNT(t.seq))" + "FROM Transaction as t WHERE t.balance < 0")
    List<Counter> findCounterByNegativeBalance();



}
