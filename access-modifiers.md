# 📖 `private`, `protected` and other access

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Kon jayga theke variable ba method dhora jabe, seta thik kore.

## 1. Definition
**Access modifiers** control where a class member can be used.

## 2. Key points
- `private`: only inside the same class.
- No word (default): inside the same package.
- `protected`: same package, and child classes in other packages.
- `public`: everywhere.
- Keep fields `private` and give methods to use them. This is **encapsulation**.

## 3. Example
```java
public class Main {
    static class Account {
        private int pin = 1234;

        public boolean checkPin(int entered) {
            return pin == entered;
        }
    }

    public static void main(String[] args) {
        Account a = new Account();
        System.out.println(a.checkPin(1234));
        System.out.println(a.checkPin(1111));
    }
}
```

**Output:**
```
true
false
```

## 4. In my code
[BankAccount.java](../OOP_Assignment2/src/com/smartbank/account/BankAccount.java): `pin` and `balance` are `private`; `annualInterestRate` is `protected`.

## 5. Common mistakes
- Thinking a child class can use the parent's `private` field by name. It cannot.
- Making everything `public` just to remove errors.

## 6. Exam questions
**Q1. Why should balance be private?**

So other classes cannot change it without checking the rules.

**Q2. Difference between default and protected?**

`protected` also allows child classes in other packages.

