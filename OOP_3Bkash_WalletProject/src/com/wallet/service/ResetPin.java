package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

public class ResetPin extends Service {
    public ResetPin() { super("0", "Reset PIN"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String nid = input.text("Your NID number");
        user.resetPin(nid, input.text("New 5 digit PIN"));
        System.out.println("PIN reset");
    }
}
