package com.smartbank.account;



public class TransactionRecord  {



    public  void printMiniStatement(BankAccount account,int enteredPin) {
        if (!account.checkPin(enteredPin)) {
            System.out.println("Invalid Pin!\n");
            return;
        }
           double  incomingTransaction=account.TransactionType1+account.TransactionType4;
           double  outgoingTransaction=account.TransactionType2+account.TransactionType3;
            System.out.printf("Recent transaction record:\n");
            System.out.printf("*.Total incoming transaction:%f\n",incomingTransaction);
            System.out.printf("*.Total outgoing transaction:%f\n",outgoingTransaction);
            System.out.printf("# Depositted:%f\n",account.TransactionType1);
            System.out.printf("# Withdrawn:%f\n",account.TransactionType2);
            System.out.printf("# Transferred:%f\n",account.TransactionType3);






    }
}
