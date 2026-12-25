package com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.PersonalAccount;

/** Every menu option is a Service. The menu only knows this parent. */
public abstract class Service {
    private final String key;
    private final String title;

    protected Service(String key, String title) {
        this.key = key;
        this.title = title;
    }

    public String getKey() { return key; }
    public String getTitle() { return title; }

    public abstract void run(PersonalAccount user, WalletStore store, Input input) throws WalletException;
}
