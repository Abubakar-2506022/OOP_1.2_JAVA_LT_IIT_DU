package com.smartbank.application;
import com.smartbank.account.BankAccount;

public class AccessModifierTest extends BankAccount {
    public AccessModifierTest(String AccountNumber, String AccountHolderName, String gender, double balance, int pin, double annualInterestRate) {
        super(AccountNumber, AccountHolderName, gender, balance, pin, annualInterestRate);
    }

    public void getAccountAccess(int eneteredPin) {
        //here this will create usage access problem though we inherited it(private field)
//        System.out.printf("Account Holders Name:%s\n", this.accountHolderName);
//        System.out.printf("Gender:%s\n", this.gender);
//        System.out.printf("Current Balance:%f\n", this.balance);
//        System.out.printf(" Transaction Limit is:%f\n", this.transactionLimit);
    }
}
