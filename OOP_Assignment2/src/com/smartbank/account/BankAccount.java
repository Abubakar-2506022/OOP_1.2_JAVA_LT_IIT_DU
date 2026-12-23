package com.smartbank.account;
import java.util.Scanner;
public class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private String gender;
    private double balance;
    private double transactionLimit;
    private int pin;
    protected double annualInterestRate;

    public BankAccount(String AccountNumber, String AccountHolderName, String gender, double startingDeposit, int pin, double annualInterestRate) {
        this.accountHolderName = AccountHolderName;
        this.accountNumber = AccountNumber;
        this.balance = balance;
        if (pin >= 1000 && pin <= 9999)
            this.pin = pin;
        else {
            System.out.printf("Wrong pin format use a 4 number pin\n");
        }
        if (startingDeposit < 100) {
            this.balance = 0;
            System.out.printf("Your initial deposit is very low!The minimum opening deposit was not met\n");

        } else {
            this.balance = startingDeposit;
            System.out.printf("Account opened successfully with %f initial balance\n", startingDeposit);
        }

        this.gender=gender;
        if (gender.equalsIgnoreCase("female")) {
            this.transactionLimit = 5000;
        } else if(gender.equalsIgnoreCase("male")||gender.equalsIgnoreCase("custom")){
            this.transactionLimit = 4500;
        }
        this.annualInterestRate=annualInterestRate;

    }
    double incomingTransaction=0;
    double outgoingTransaction=0;
    double TransactionType1=0;
    double TransactionType2=0;
    double TransactionType3=0;
    double TransactionType4=0;


    public double getBalance(int enteredPin) {
        if (enteredPin == pin) {
            return balance;
        }
        System.out.println("Invalid pin!\n");
        return -1;
    }
    boolean checkPin(int enteredPin){

            return this.pin==enteredPin;

    }

    public void getAccountSummary(int enteredPin) {
        if (enteredPin == pin) {
            System.out.printf("Account Number:%s\n", accountNumber);
            System.out.printf("Account Holders Name:%s\n", accountHolderName);
            System.out.printf("Gender:%s\n", gender);
            System.out.printf("Current Balance:%f\n", balance);
            System.out.printf(" Transaction Limit is:%f\n", transactionLimit);
        } else {
            System.out.println("Invalid pin!\n");
        }
    }

    public void deposit(double amount, int enteredPin) {
        if ((amount > 0) && (amount <= 20000) && (enteredPin == pin)){
            balance += amount;
            TransactionType1+=amount;
            System.out.printf("TK %f Deposited\n ", amount);

        } else if ((amount < 0) && (amount >= 20000)) {
            System.out.printf("An error amount deposited\n");
        } else if(enteredPin!=pin){
            System.out.println("Invalid pin!\n");
        }
    }

    public void withdraw(double amount, int enteredPin) {


        if ((amount > 0 )&& (amount <= transactionLimit )&& (amount <=balance )&&( enteredPin == pin)) {
            balance -= amount;
            TransactionType2+=amount;
            System.out.printf("Tk %f withdrawn\n", amount);

        } else if (amount < 0) {
            System.out.printf("Invalid amount withdrawn \n");
        } else if (amount > transactionLimit) {
            System.out.printf("Transaction  limit was exceeded \n");
        } else if (amount > balance) {
            System.out.printf("Insufficient funds \n");
        } else if(enteredPin!=pin){
            System.out.println("Invalid pin!\n");
        }

    }
    public void addTransferredAmount(double amount){
        if ((amount > 0) && (amount <= 20000)) {
            balance += amount;
            TransactionType4+=amount;

        }
        else if ((amount < 0) && (amount >= 20000)) {
            System.out.printf("An error amount transferred\n");
        }


    }
    public void deductTransferAmount(double amount,int enteredPin){
        if ((amount > 0 )&& (amount <= transactionLimit )&& (amount <=balance )&&( enteredPin == pin)) {
            balance -= amount;
            TransactionType3+=amount;

        } else if (amount < 0) {
            System.out.printf("Invalid amount transferred\n");
        } else if (amount > transactionLimit) {
            System.out.printf("Transaction  limit was exceeded \n");
        } else if (amount > balance) {
            System.out.printf("Insufficient funds \n");
        } else if(enteredPin!=pin){
            System.out.println("Invalid pin!\n");
        }
    }

    public void TransferBalance(BankAccount receiver, double amount, int enteredPin) {
//here receiver.deposit takes amount and receivers pin as parameter but i can't use any setter function to get it so make another function it will hepl to just adding the amount
        if (amount > 0 && amount <= transactionLimit && amount <= balance && enteredPin == pin) {
            this.deductTransferAmount(amount,enteredPin);
            receiver.addTransferredAmount(amount);
            System.out.printf("Transfer successfull!\n");
        } else if (amount < 0) {
            System.out.printf("Invalid amount transferred \n");
        } else if (amount > transactionLimit) {
            System.out.printf("Transaction  limit was exceeded \n");
        } else if (amount > balance) {
            System.out.printf("Insufficient funds \n");
        } else if(enteredPin!= pin){
            System.out.println("Invalid pin!\n");
        }

    }


    public void changePin(int oldPin, int newPin) {
        if (oldPin == pin && newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
            System.out.println("PIN changed successfully.\n");
            System.out.printf("New pin:%d\n", pin);
        } else {
            System.out.println("Invalid PIN or wrong format new PIN.\n");
        }
    }


}
    









