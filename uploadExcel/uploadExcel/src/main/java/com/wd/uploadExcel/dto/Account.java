package com.wd.uploadExcel.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "account")
public class Account {

    @Id
    private int accountId;

    private String accountName;
    private String accountStatus;
    private int serviceTime;
    private int minServiceTime;
    private int visitFrequency;

    // Default Constructor (Required by JPA)
    public Account() {
    }

    // Parameterized Constructor
    public Account(int accountId,
                   String accountName,
                   String accountStatus,
                   int serviceTime,
                   int minServiceTime,
                   int visitFrequency) {

        this.accountId = accountId;
        this.accountName = accountName;
        this.accountStatus = accountStatus;
        this.serviceTime = serviceTime;
        this.minServiceTime = minServiceTime;
        this.visitFrequency = visitFrequency;
    }

    // Getters and Setters

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public int getServiceTime() {
        return serviceTime;
    }

    public void setServiceTime(int serviceTime) {
        this.serviceTime = serviceTime;
    }

    public int getMinServiceTime() {
        return minServiceTime;
    }

    public void setMinServiceTime(int minServiceTime) {
        this.minServiceTime = minServiceTime;
    }

    public int getVisitFrequency() {
        return visitFrequency;
    }

    public void setVisitFrequency(int visitFrequency) {
        this.visitFrequency = visitFrequency;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountId=" + accountId +
                ", accountName='" + accountName + '\'' +
                ", accountStatus='" + accountStatus + '\'' +
                ", serviceTime=" + serviceTime +
                ", minServiceTime=" + minServiceTime +
                ", visitFrequency=" + visitFrequency +
                '}';
    }
}
