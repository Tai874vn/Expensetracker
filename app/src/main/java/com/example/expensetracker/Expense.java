package com.example.expensetracker;

public class Expense {
    private String title;
    private double cost;
    private String entryDate;

    public Expense(String title, double cost, String entryDate) {
        this.title     = title;
        this.cost      = cost;
        this.entryDate = entryDate;
    }

    public String getName()              { return title; }
    public void setName(String title)    { this.title = title; }

    public double getAmount()            { return cost; }
    public void setAmount(double cost)   { this.cost = cost; }

    public String getDate()                  { return entryDate; }
    public void setDate(String entryDate)    { this.entryDate = entryDate; }
}