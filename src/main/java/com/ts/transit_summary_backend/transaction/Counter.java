package com.ts.transit_summary_backend.transaction;

//POJO
public class Counter {
    private String name;
    private Integer total;

    public Counter() {
    }
    public Counter(String name, Integer total) {
        this.name = name;
        this.total = total;
    }

    public Counter(String name, Long total) {
        this.name = name;
        this.total = (int) (long) total;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getTotal() {
        return total;
    }
    public void setTotal(Integer total) {
        this.total = total;
    }
}
