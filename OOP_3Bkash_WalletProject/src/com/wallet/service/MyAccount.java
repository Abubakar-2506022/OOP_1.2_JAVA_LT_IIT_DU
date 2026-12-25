package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class MyAccount extends Service {
    public MyAccount() { super("9", "My Account"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String choice = input.choose("My Account", "Check Balance", "Statement", "Change PIN",
                "Priyo Numbers", "Update MNP Info", "Confirm iBanking");
        switch (choice) {
            case "Check Balance":
                user.verifyPin(input.text("PIN"));
                System.out.printf("Balance: %.2f%n", user.getBalance());
                break;
            case "Statement":
                user.verifyPin(input.text("PIN"));
                if (user.getHistory().isEmpty()) System.out.println("No transactions yet");
                for (Transaction t : user.getHistory()) System.out.println(t);
                break;
            case "Change PIN":
                String oldPin = input.text("Old PIN");
                String newPin = input.text("New 5 digit PIN");
                if (!newPin.equals(input.text("Confirm new PIN"))) throw new WalletException("PINs do not match");
                user.changePin(oldPin, newPin);
                System.out.println("PIN changed");
                break;
            case "Priyo Numbers":
                priyo(user, store, input);
                break;
            case "Update MNP Info":
                String operator = input.choose("New operator", "Robi", "Airtel", "Banglalink", "Grameenphone", "Teletalk");
                System.out.println("(Practice) Operator updated to " + operator);
                break;
            default:
                System.out.println(" No ibank request is waiting");
        }
    }

    private void priyo(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String choice = input.choose("Priyo Numbers", "Add", "Remove", "List");
        if (choice.equals("List")) {
            System.out.println(user.getPriyoNumbers());
            return;
        }
        String number = input.text("Number");
        if (choice.equals("Add")) {
            store.find(number, PersonalAccount.class);
            user.addPriyo(number);
        } else {
            user.removePriyo(number);
        }
        System.out.println("Priyo list updated");
    }
}
