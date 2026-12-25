package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class Microfinance extends Service {
    public Microfinance() { super("7", "Microfinance"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String org = input.choose("Organization", "BRAC", "ASA", "BURO Bangladesh", "Shakti Foundation");
        String memberId = input.text("Member ID");
        if (memberId.isEmpty()) throw new WalletException("Member ID is required");
        double amount = input.amount("Amount");
        String reference = input.text("Reference");
        user.verifyPin(input.text("PIN"));
        user.debit(TxnType.MICROFINANCE, amount, 0, org + ": " + memberId + " \nReference: " + reference);
        System.out.println("Installment paid");
    }
}
