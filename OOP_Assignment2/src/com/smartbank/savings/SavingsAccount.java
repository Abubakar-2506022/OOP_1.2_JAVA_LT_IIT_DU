package com.smartbank.savings;

import com.smartbank.account.BankAccount;//We are importing the only class of the whole package (it is important to understand)
import java.util.Scanner;
    public class SavingsAccount extends BankAccount {
        public SavingsAccount(String AccountNumber, String AccountHolderName, String gender, double balance, int pin, double annualInterestRate) {
            super(AccountNumber, AccountHolderName, gender,balance, pin,annualInterestRate);
        }
        public void showAnnualInterest(int enteredPin){
             double balance=getBalance(enteredPin);
            double annualInterest=balance*(annualInterestRate/100);

            System.out.printf("Annual Interest is:%f\n",annualInterest);
        }

}


