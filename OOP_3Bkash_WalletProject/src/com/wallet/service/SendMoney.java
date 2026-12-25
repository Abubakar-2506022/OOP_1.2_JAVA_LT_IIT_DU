package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class SendMoney extends Service {
    private static final double CHARGE = 5;   // practice value

    public SendMoney() { super("1", "Send Money"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        PersonalAccount receiver = store.find(input.text("Receiver number"), PersonalAccount.class);
        if (receiver == user) throw new WalletException("You cannot send money to yourself");
        double amount = input.amount("Amount");
        String reference = input.text("Reference");
        double charge = user.isPriyo(receiver.getNumber()) ? 0 : CHARGE;
        user.verifyPin(input.text("PIN"));
        user.debit(TxnType.SEND_MONEY, amount, charge, "to " + receiver.getNumber() + " " + reference);
        receiver.credit(TxnType.RECEIVED, amount, "from " + user.getNumber());
        System.out.println("Money sent. Charge: " + charge);
    }
}
