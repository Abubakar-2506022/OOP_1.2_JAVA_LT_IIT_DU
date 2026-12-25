# 📖 `enum`

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Nirdishto kichu choice er list.

## 1. Definition
An **enum** is a type with a fixed set of constant values.

## 2. Key points
- Values are written in capital letters by convention.
- A misspelled value gives a compile error.
- Compare with `==`.
- Works with `switch`.
- `values()` gives all of them.

## 3. Example
```java
public class Main {
    enum TxnType { SEND_MONEY, CASH_OUT }

    public static void main(String[] args) {
        TxnType t = TxnType.CASH_OUT;
        System.out.println(t);
        for (TxnType x : TxnType.values()) {
            System.out.println(x);
        }
    }
}
```

**Output:**
```
CASH_OUT
SEND_MONEY
CASH_OUT
```

## 4. In my code
[TxnType.java](../OOP_3Bkash_WalletProject/src/com/wallet/model/TxnType.java): It lists every transaction type of the wallet.

## 5. Common mistakes
- Using plain text like `"cashout"` where an enum is safer.

## 6. Exam questions
**Q1. Why use an enum instead of String?**

The compiler rejects values that are not in the list.

