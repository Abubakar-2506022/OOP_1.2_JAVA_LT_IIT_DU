package com.wallet.model;

import com.wallet.exception.WalletException;
import java.util.ArrayList;

public class PersonalAccount extends Account {
    private static final int MAX_PRIYO = 5;
    private final ArrayList<String> priyoNumbers = new ArrayList<>();

    public PersonalAccount(String number, String name, String nid, String pin) throws WalletException {
        super(number, name, nid, pin);
    }

    @Override
    public String type() { return "Personal"; }

    public void addPriyo(String number) throws WalletException {
        if (priyoNumbers.contains(number)) throw new WalletException("Already a Priyo number");
        if (priyoNumbers.size() >= MAX_PRIYO) throw new WalletException("Only 5 Priyo numbers allowed");
        priyoNumbers.add(number);
    }

    public void removePriyo(String number) throws WalletException {
        if (!priyoNumbers.contains(number)) throw new WalletException("Not in your Priyo list");
        priyoNumbers.remove(number);
    }

    public boolean isPriyo(String number) { return priyoNumbers.contains(number); }
    public ArrayList<String> getPriyoNumbers() { return new ArrayList<>(priyoNumbers); }
}
