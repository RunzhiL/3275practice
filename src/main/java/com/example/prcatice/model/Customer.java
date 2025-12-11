package com.example.prcatice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table()
public class Customer {
    public Customer() {}
    @Id
    private int customerNumber;
    private String customerName;
    private double deposit;
    private int years;
    private String savingType;

    public Customer(int customerNumber, String customerName, double deposit, int years, String savingType){
        this.customerNumber=customerNumber;
        this.customerName=customerName;
        this.deposit=deposit;
        this.years=years;
        this.savingType=savingType;
    }

    public int getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getDeposit() {
        return deposit;
    }

    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }

    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }

    public String getSavingType() {
        return savingType;
    }

    public void setSavingType(String savingType) {
        this.savingType = savingType;
    }

}
