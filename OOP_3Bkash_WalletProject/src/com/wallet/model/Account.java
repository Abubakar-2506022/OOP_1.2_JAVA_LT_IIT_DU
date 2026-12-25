package com.wallet.model;

import com.wallet.exception.WalletException;
import java.util.ArrayList;

/** abstract:  it is personal, agent or merchant. */
public abstract class Account {
    private static final int MAX_WRONG_PIN = 3;

    private final String number;
    private final String name;
    private final String nid;
    private String pin;
    private double balance;
    private int wrongPinCount;
    private final ArrayList<Transaction> history = new ArrayList<>();

    protected Account(String number, String name, String nid, String pin) throws WalletException {
        checkPinFormat(pin);
        this.number = number;
        this.name = name;
        this.nid = nid;
        this.pin = pin;
    }

    public abstract String type();

    private static void checkPinFormat(String pin) throws WalletException {
        if (!pin.matches("\\d{5}")) {
            throw new WalletException("PIN must be exactly 5 digits");
        }
    }

    public void verifyPin(String entered) throws WalletException {
        if (wrongPinCount >= MAX_WRONG_PIN) {
            throw new WalletException("PIN is locked. Use Reset PIN");
        }
        if (!pin.equals(entered)) {
            wrongPinCount++;
            throw new WalletException("Wrong PIN");
        }
        wrongPinCount = 0;
    }

    public void changePin(String oldPin, String newPin) throws WalletException {
        verifyPin(oldPin);
        checkPinFormat(newPin);
        pin = newPin;
    }

    public void resetPin(String enteredNid, String newPin) throws WalletException {
        if (!nid.equals(enteredNid)) {
            throw new WalletException("NID does not match");
        }
        checkPinFormat(newPin);
        pin = newPin;
        wrongPinCount = 0;
    }

    /** Money entered. */
    public void credit(TxnType type, double amount, String details) throws WalletException {
        checkAmount(amount);
        balance += amount;
        history.add(new Transaction(type, amount, 0, details));
    }

    /** Money goes out, with its charge. */
    public void debit(TxnType type, double amount, double charge, String details) throws WalletException {
        checkAmount(amount);
        if (amount + charge > balance) {
            throw new WalletException("Insufficient balance. Needed: " + (amount + charge));
        }
        balance -= amount + charge;
        history.add(new Transaction(type, amount, charge, details));
    }

    private static void checkAmount(double amount) throws WalletException {
        if (!(amount > 0) || Double.isInfinite(amount)) {
            throw new WalletException("Amount must be a positive number");
        }
    }

    public String getNumber() { return number; }
    public String getName() { return name; }
    public double getBalance() { return balance; }
    public ArrayList<Transaction> getHistory() { return new ArrayList<>(history); }
}
