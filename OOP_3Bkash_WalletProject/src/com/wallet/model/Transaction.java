package com.wallet.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-YY HH:mm:ss");

    private final TxnType type;
    private final double amount;
    private final double charge;
    private final String details;
    private final LocalDateTime time = LocalDateTime.now();

    public Transaction(TxnType type, double amount, double charge, String details) {
        this.type = type;
        this.amount = amount;
        this.charge = charge;
        this.details = details;
    }

    @Override
    public String toString() {
        return String.format("%s | %-16s | %.2f | charge %.2f | %s",
                time.format(FORMAT), type, amount, charge, details);
    }
}
