# 📖 Custom exception

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Nijer banano error, jate niyom bhangle janano jay.

## 1. Definition
A **custom exception** is your own exception class for a rule of your program.

## 2. Key points
- `extends Exception` makes it **checked**: it must be caught or declared.
- `throw` creates the problem.
- `throws` warns that a method may fail.
- `catch` handles it.
- `finally` runs with or without an error.

## 3. Example
```java
public class Main {
    static class WalletException extends Exception {
        WalletException(String message) { super(message); }
    }

    static void cashOut(double balance, double amount) throws WalletException {
        if (amount > balance) {
            throw new WalletException("Insufficient balance");
        }
        System.out.println("Done");
    }

    public static void main(String[] args) {
        try {
            cashOut(100, 500);
        } catch (WalletException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("End");
        }
    }
}
```

**Output:**
```
Insufficient balance
End
```

## 4. In my code
[WalletException.java](../OOP_3Bkash_WalletProject/src/com/wallet/exception/WalletException.java): Wrong PIN, low balance and bad numbers all throw `WalletException`.

## 5. Common mistakes
- Confusing `throw` with `throws`.
- Leaving a `catch` block empty, which hides the error.

## 6. Exam questions
**Q1. Checked vs unchecked exception?**

Checked ones must be caught or declared. Unchecked ones extend `RuntimeException`.

