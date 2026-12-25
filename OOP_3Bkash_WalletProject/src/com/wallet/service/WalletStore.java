package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.Account;
import com.wallet.model.PersonalAccount;
import com.wallet.model.TxnType;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;

/** Keeps all accounts, and money databse...I still learning file system so that can't make a datbase saved file. */
public class WalletStore {
    private static final int CLAIM_HOURS = 72;

    private static class Pending {
        PersonalAccount sender;
        String receiver;
        double amount;
        LocalDateTime expires;
    }

    // HashMap: find an account  directly, 
    private final HashMap<String, Account> accounts = new HashMap<>();
    private final ArrayList<Pending> pending = new ArrayList<>();

    public static void checkNumber(String number) throws WalletException {
        if (!number.matches("01\\d{9}")) {
            throw new WalletException("Mobile number must be 11 digits and start with 01");
        }
    }

    public boolean exists(String number) { return accounts.containsKey(number); }

    public void add(Account account) throws WalletException {
        checkNumber(account.getNumber());
        if (exists(account.getNumber())) throw new WalletException("This number already has an account");
        accounts.put(account.getNumber(), account);
        claimPending(account);
    }

    public Account find(String number) throws WalletException {
        Account account = accounts.get(number);
        if (account == null) throw new WalletException("No account with number " + number);
        return account;
    }

    /** Finds an account and also checks that it is the right kind. */
    public <T extends Account> T find(String number, Class<T> kind) throws WalletException {
        Account account = find(number);
        if (!kind.isInstance(account)) {
            throw new WalletException(number + " is not a " + kind.getSimpleName());
        }
        return kind.cast(account);
    }

    public void hold(PersonalAccount sender, String receiver, double amount) {
        Pending p = new Pending();
        p.sender = sender;
        p.receiver = receiver;
        p.amount = amount;
        p.expires = LocalDateTime.now().plusHours(CLAIM_HOURS);
        pending.add(p);
    }

    private void claimPending(Account account) throws WalletException {
        refundExpired(LocalDateTime.now());
        for (Pending p : new ArrayList<>(pending)) {
            if (p.receiver.equals(account.getNumber())) {
                account.credit(TxnType.RECEIVED, p.amount, "from " + p.sender.getNumber());
                pending.remove(p);
            }
        }
    }

    public void refundExpired(LocalDateTime now) throws WalletException {
        for (Pending p : new ArrayList<>(pending)) {
            if (now.isAfter(p.expires)) {
                p.sender.credit(TxnType.REFUND, p.amount, "unclaimed by " + p.receiver);
                pending.remove(p);
            }
        }
    }
}
