# 👛 Assignment 03: Wallet Project (bKash practice)

[⬅ Back to main page](../README.md)

A console practice program. No real money or bKash connection.

**Menu:** Send Money · Non-User · Recharge · Payment · Cash Out · Pay Bill · Microfinance · Download App · My Account · Reset PIN

| Package | Main files |
|---------|------------|
| `app` | [Main](src/com/wallet/app/Main.java) (start here) |
| `model` | [Account](src/com/wallet/model/Account.java) · [Transaction](src/com/wallet/model/Transaction.java) |
| `service` | [Service](src/com/wallet/service/Service.java) · [SendMoney](src/com/wallet/service/SendMoney.java) · [WalletStore](src/com/wallet/service/WalletStore.java) |
| `exception` | [WalletException](src/com/wallet/exception/WalletException.java) |

**Run** (from the main folder):

```bash
javac -d out $(find OOP_3Bkash_WalletProject/src -name "*.java")
java -cp out com.wallet.app.Main
```

**Demo login:** `01700000001`, PIN `12345`

*Last updated: 25/12/2026*
