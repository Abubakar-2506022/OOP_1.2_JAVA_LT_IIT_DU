package com.smartbank.application;

import java.util.Scanner;

import com.smartbank.account.AccountService;
import com.smartbank.account.BankAccount;
import com.smartbank.account.TransactionRecord;
import com.smartbank.savings.SavingsAccount;

public class AccountManagement {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Account1 ID:");
        String accountID = input.nextLine();

        System.out.println("Enter BankAccount holders name:");
        String name = input.nextLine();

        System.out.println("Enter Account holders gender:");
        String gender = input.nextLine();


        System.out.println("Enter Account Holders initial deposit:");
        double startingDeposit = input.nextDouble();

        System.out.printf("Create a 4 digit pin:");
        int pin=input.nextInt();

        System.out.printf("Enter annual interstRate:");
        double annualInterestRate=input.nextDouble();


        BankAccount account1 = new BankAccount(accountID, name, gender, startingDeposit,pin,annualInterestRate);
        SavingsAccount account11=new SavingsAccount(accountID, name, gender, startingDeposit,pin,annualInterestRate);
        input.nextLine();

        System.out.printf("Enter Account2 ID:");
         accountID = input.nextLine();

        System.out.printf("Enter BankAccount holders name:");
         name = input.nextLine();

        System.out.printf("Enter Account holders gender:");
         gender = input.nextLine();


        System.out.printf("Enter Account Holders initial deposit:");
         startingDeposit = input.nextDouble();

        System.out.printf("Create a 4 digit pin:");
         pin=input.nextInt();

        System.out.printf("Enter annual interstRate:");
        annualInterestRate=input.nextDouble();
        BankAccount account2 = new BankAccount(accountID, name, gender, startingDeposit,pin,annualInterestRate);
        SavingsAccount account22=new SavingsAccount(accountID, name, gender, startingDeposit,pin,annualInterestRate);


        while (true) {

            System.out.printf(
                            "========== BANGLADESH SMART BANK ==========\n"+

                            "\n1. Deposit\n" +
                            "2. Withdraw \n" +
                            "3. Transfer Funds\n" +
                            "4. Check Balance\n" +
                            "5. View Account Summary\n" +
                                    "6. Change Pin\n" +
                            "7. View mini statement\n" +
                            "8. Show savings interest\n" +
                            "0. Exit\n\n" +
                            "Enter your choice:\n"
            );

            int choice = input.nextInt();

            switch (choice) {


                case 1:
                    System.out.printf("Which amount do you want to deposit:");
                    double depositAmt = input.nextDouble();
                    System.out.printf("Enter your 4 digit pin Number:");
                    int enteredPin=input.nextInt();
                    account1.deposit(depositAmt,enteredPin);
                    break;

                case 2:
                    System.out.printf("Which amount do you want to withdraw:");
                    double withdrawAmt = input.nextDouble();
                    System.out.printf("Enter your 4 digit pin Number:");
                    enteredPin=input.nextInt();
                    account1.withdraw(withdrawAmt,enteredPin);
                    break;

                case 3:
                        System.out.printf("What amounts of money do you want to transfer from account 1 to account 2:");
                        double amount = input.nextDouble();
                        System.out.printf("Enter senders 4 digit pin Number:");
                         enteredPin=input.nextInt();
                        account1.TransferBalance(account2,amount,enteredPin);

                    break;

                case 4:
                    System.out.printf("Enter senders 4 digit pin Number:");
                     enteredPin=input.nextInt();
                    System.out.printf("Now this account has %f tk\n", account1.getBalance(enteredPin));
                    break;

                case 5:
                    System.out.printf("Enter account 4 digit pin Number:");
                    enteredPin=input.nextInt();
                    account1.getAccountSummary(enteredPin);
                    System.out.printf("Enter account 4 digit pin Number:");
                    int enteredPin1=input.nextInt();
                    account2.getAccountSummary(enteredPin1);

                    break;

                case 6:
                    System.out.printf("Enter old 4 digit pin Number:");
                    int oldPin=input.nextInt();
                    System.out.printf("Enter new 4 digit pin:");
                    int newPin=input.nextInt();
                    account1.changePin(oldPin,newPin);
                    break;

                case 7:
                      System.out.printf("Enter account 4 digit pin Number:");
                    enteredPin=input.nextInt();
                    TransactionRecord record=new TransactionRecord();

                    record.printMiniStatement(account1,enteredPin);
                    break;
                case 8:
                    AccountService service=new AccountService();
                    service.performInternalCheck(account1);
                    System.out.printf("\nEnter account1's 4 digit pin Number:");
                    enteredPin=input.nextInt();
                    account11.showAnnualInterest(enteredPin);
                    System.out.printf("Enter account2's 4 digit pin Number:");
                    enteredPin1=input.nextInt();
                    account22.showAnnualInterest(enteredPin1);
                    break;

                case 0:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.printf("Enter right choice\n");
                    break;
            }
        }
    }
}
