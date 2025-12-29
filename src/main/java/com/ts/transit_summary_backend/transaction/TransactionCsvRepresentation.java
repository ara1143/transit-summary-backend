package com.ts.transit_summary_backend.transaction;

import com.opencsv.bean.CsvBindByName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//don't use the following on JPA Entity classes unless you look into it further
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionCsvRepresentation {

    @CsvBindByName(column = "Sequence Number")
    private Integer seq;
    @CsvBindByName(column = "Service Provider Name")
    private String service_provider;
    @CsvBindByName(column = "Location")
    private String location;
    @CsvBindByName(column = "Type")
    private String transaction_type;
    @CsvBindByName(column = "Service Class")
    private String service_class;
    @CsvBindByName(column = "Discount Sum")
    private Double discount_sum;
    @CsvBindByName(column = "Amount")
    private Double amount;
    @CsvBindByName(column = "Balance")
    private Double balance;
}
