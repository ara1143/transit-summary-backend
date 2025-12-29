package com.ts.transit_summary_backend.transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    void deleteBySeq(Integer transactionSeq);

    //optional used incase transaction can't be found by transactionSeq in repo, bc it doesn't exist
    Optional<Transaction> findBySeq(Integer transactionSeq);
}
