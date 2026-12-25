package com.wallet.model;

import com.wallet.exception.WalletException;

public class AgentAccount extends Account {
    public AgentAccount(String number, String name, String nid, String pin) throws WalletException {
        super(number, name, nid, pin);
    }

    @Override
    public String type() { return "Agent"; }
}
