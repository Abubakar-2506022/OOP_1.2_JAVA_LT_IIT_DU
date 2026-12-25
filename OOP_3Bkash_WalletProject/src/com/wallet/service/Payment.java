package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class Payment extends Service {
    public Payment() { super("4", "Payment"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        MerchantAccount shop = store.find(input.text("Merchant number"), MerchantAccount.class);
        double amount = input.amount("Amount");
        String reference = input.text("Reference");
        user.verifyPin(input.text("PIN"));
        user.debit(TxnType.PAYMENT, amount, 0, shop.getName() + "  Reference:" +reference );
        shop.credit(TxnType.RECEIVED, amount, "from " + user.getNumber());
        System.out.println("Payment successful");
    }
}
