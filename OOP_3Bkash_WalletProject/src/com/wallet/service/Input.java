package com.wallet.service;

import com.wallet.exception.WalletException;
import java.util.Scanner;

//whene taking many inputs i can use this method instead scanner everytime
public class Input {
    private final Scanner scanner = new Scanner(System.in);

    public String text(String question) {
        System.out.print(question + ": ");
        return scanner.nextLine().trim();
    }

  
    public double amount(String question) {
        while (true) {
            try {
                double value = Double.parseDouble(text(question));
                if (value > 0 && !Double.isInfinite(value)) return value;
                System.out.println("Amount must be more than 0");
            } catch (NumberFormatException e) {
                System.out.println("Please type a number");
            }
        }
    }
    //this is also like switch(when all times ihf i need to make any menu then i can just take the method)
    public String choose(String title, String... options) throws WalletException {
        System.out.println(title);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
        String answer = text("Choose");
        for (int i = 0; i < options.length; i++) {
            if (answer.equals(String.valueOf(i + 1))) return options[i];
        }
        throw new WalletException("Invalid choice");
    }
}
