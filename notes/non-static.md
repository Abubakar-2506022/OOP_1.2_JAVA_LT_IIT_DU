# 📖 Non-static (instance)

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Protita object er nijer alada copy.

## 1. Definition
A **non-static** (instance) member belongs to an object. Each object has its own values.

## 2. Key points
- Written without the word `static`.
- You need an object: `a.balance`.
- Changing one object does not change another.
- Instance methods can use both instance and static members.
- `this` refers to the current object.

## 3. Example
```java
public class Main {
    static class Account {
        double balance;

        void deposit(double amount) { balance += amount; }
    }

    public static void main(String[] args) {
        Account a = new Account();
        Account b = new Account();
        a.deposit(500);
        System.out.println(a.balance);
        System.out.println(b.balance);
    }
}
```

**Output:**
```
500.0
0.0
```

## 4. In my code
[Account.java](../OOP_3Bkash_WalletProject/src/com/wallet/model/Account.java): `balance` and `getBalance()` are non-static, so each account has its own money.

## 5. Common mistakes
- Calling an instance method with the class name.

## 6. Exam questions
**Q1. Difference between static and non-static variables?**

Static: one shared copy in the class. Non-static: one copy in each object.

