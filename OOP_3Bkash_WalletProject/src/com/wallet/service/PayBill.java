package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class PayBill extends Service {
    public PayBill() { super("6", "Pay Bill"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String category = input.choose("Category", "Electricity", "Gas", "Water", "Internet & TV", "Telephone & Others");
        String period = input.choose("Billing period", "This Month", "Other Month");
        String billNo = input.text("Meter / Account / Bill number");
        if (billNo.isEmpty()) throw new WalletException("Bill number is required");
        double amount = input.amount("Amount");
        user.verifyPin(input.text("PIN"));
        user.debit(TxnType.PAY_BILL, amount, 0, "category:" +category+ " Time Period:" + period + "Bil no: " + billNo);
        System.out.println("Bill paid");
    }
}
