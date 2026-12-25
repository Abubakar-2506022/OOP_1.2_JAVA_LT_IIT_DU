package com.wallet.exception;

/** Any rule of the wallet that was broken. */
public class WalletException extends Exception {
    public WalletException(String message) {
        super(message);
    }
}
