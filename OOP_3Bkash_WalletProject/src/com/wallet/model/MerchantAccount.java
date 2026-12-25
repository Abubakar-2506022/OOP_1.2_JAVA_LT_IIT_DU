package com.wallet.model;

import com.wallet.exception.WalletException;

public class MerchantAccount extends Account {
    public MerchantAccount(String number, String name, String nid, String pin) throws WalletException {
        super(number, name, nid, pin);
    }

    @Override
    public String type() { return "Merchant"; }
}
