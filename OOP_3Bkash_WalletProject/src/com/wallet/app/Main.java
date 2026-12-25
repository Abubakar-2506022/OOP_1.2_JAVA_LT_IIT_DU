package com.wallet.app;

import com.wallet.exception.WalletException;
import com.wallet.model.*;
import com.wallet.service.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Main {
    private static final WalletStore store = new WalletStore();
    private static final Input input = new Input();

    public static void main(String[] args) {
        try {
            addSampleAccounts();
            startMenu();
        } catch (WalletException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("Input closed");
        }
    }

    private static void addSampleAccounts() throws WalletException {
        PersonalAccount rahim = new PersonalAccount("01700000001", "Rahim", "1111", "12345");
        rahim.credit(TxnType.RECEIVED, 10000, "opening money");
        store.add(rahim);
        store.add(new PersonalAccount("01700000002", "Sadia", "2222", "12345"));
        store.add(new AgentAccount("01800000001", "Karim Agent", "3333", "12345"));
        store.add(new MerchantAccount("01900000001", "Nila Store", "4444", "12345"));
    }

    private static void startMenu() throws WalletException {
        while (true) {
            System.out.println("\n=== Mobile WALLET ===\n1. Login\n2. Register\n0. Exit");
            String choice = input.text("Choose");
            try {
                if (choice.equals("0")) return;
                if (choice.equals("1")) {
                    userMenu(store.find(input.text("Your number"), PersonalAccount.class));
                } else if (choice.equals("2")) {
                    store.add(new PersonalAccount(input.text("Number"), input.text("Name"),
                            input.text("NID"), input.text("New 5 digit PIN")));
                    System.out.println("Account created");
                } else {
                    System.out.println("Invalid choice");
                }
            } catch (WalletException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void userMenu(PersonalAccount user) throws WalletException {
        // one list holds all kinds of Service: polymorphism
        List<Service> services = new ArrayList<>(List.of(
                new SendMoney(), new SendToNonUser(), new MobileRecharge(), new Payment(),
                new CashOut(), new PayBill(), new Microfinance(), new DownloadApp(),
                new MyAccount(), new ResetPin()));

        while (true) {
            store.refundExpired(LocalDateTime.now());
            System.out.println("\n--- Hello " + user.getName() + " ---");
            for (Service s : services) System.out.println(s.getKey() + ". " + s.getTitle());
            System.out.println("x. Logout");
            String choice = input.text("Choose");
            if (choice.equalsIgnoreCase("x")) return;

            try {
                find(services, choice).run(user, store, input);
            } catch (WalletException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static Service find(List<Service> services, String key) throws WalletException {
        for (Service s : services) {
            if (s.getKey().equals(key)) return s;
        }
        throw new WalletException("Invalid choice");
    }
}
