# 📖 `static`

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** static jinish class er, shob object mile ektai.

## 1. Definition
A **static** member belongs to the class itself, not to any one object.

## 2. Key points
- Only one copy exists, shared by all objects.
- Call it with the class name: `Main.count`.
- No object is needed.
- A static method cannot directly use non-static fields.
- `main` is static so Java can start without an object.

## 3. Example
```java
public class Main {
    static class Account {
        static int count = 0;

        Account() { count++; }

        static void showCount() { System.out.println("Accounts: " + count); }
    }

    public static void main(String[] args) {
        new Account();
        new Account();
        Account.showCount();
    }
}
```

**Output:**
```
Accounts: 2
```

## 4. In my code
[WalletStore.java](../OOP_3Bkash_WalletProject/src/com/wallet/service/WalletStore.java): `checkNumber` is static: it checks a number without needing any store object.

## 5. Common mistakes
- Using a non-static field inside a static method without an object.
- Making balance static, so every account would share one balance.

## 6. Exam questions
**Q1. Why is main static?**

The JVM calls it before any object exists.

