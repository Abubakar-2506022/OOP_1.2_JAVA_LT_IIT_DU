package com.wallet.model;

/** enum = a fixed list of choices, so spelling mistakes are impossible. */
public enum TxnType {
    SEND_MONEY, RECEIVED, SEND_TO_NON_USER, REFUND, RECHARGE,
    PAYMENT, CASH_OUT, PAY_BILL, MICROFINANCE
}
