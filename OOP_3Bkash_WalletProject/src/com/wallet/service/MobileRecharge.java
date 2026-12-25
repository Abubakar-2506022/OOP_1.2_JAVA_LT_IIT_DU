package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class MobileRecharge extends Service {
    public MobileRecharge() { super("3", "Mobile Recharge"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String operator = input.choose("Operator", "Robi", "Airtel", "Banglalink", "Grameenphone", "Teletalk");
        String plan = input.choose("Account type", "Prepaid", "Postpaid");
        String number = input.text("Mobile number");
        WalletStore.checkNumber(number);
        double amount = input.amount("Amount");
        user.verifyPin(input.text("PIN"));
        user.debit(TxnType.RECHARGE, amount, 0, operator + " "  + "Number: " + number);
        System.out.println("Recharge successful");
    }
}
