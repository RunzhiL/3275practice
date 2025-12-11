package com.example.prcatice.model;

public class InvestmentRow {
    private int year;
    private double starting;
    private double interest;
    private double ending;

    public InvestmentRow(int year, double starting, double interest, double ending) {
        this.year = year;
        this.starting = starting;
        this.interest = interest;
        this.ending = ending;
    }
    public int getYear() { return year; }
    public double getStarting() { return starting; }
    public double getInterest() { return interest; }
    public double getEnding() { return ending; }
}
