package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class SendToNonUser extends Service {
    public SendToNonUser() { super("2", "Send Money to Non-User"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String number = input.text("Receiver mobile number");
        WalletStore.checkNumber(number);
        if (store.exists(number)) throw new WalletException("This number has an account. Use Send Money");
        double amount = input.amount("Amount");
        String reference = input.text("Reference");
        user.verifyPin(input.text("PIN"));
        user.debit(TxnType.SEND_TO_NON_USER, amount, 0, "to " + number + "  Reference:" + reference );
        store.hold(user, number, amount);
        System.out.println("Sent. It returns to you if not claimed in 72 hours");
    }
}
