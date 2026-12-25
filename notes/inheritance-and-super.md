# 📖 `extends` and `super`

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Child class parent er jinish pay. super diye parent ke daka hoy.

## 1. Definition
**Inheritance** lets a child class reuse the fields and methods of a parent class using `extends`.

## 2. Key points
- Use it only when "child **is a** parent".
- `super(...)` calls the parent constructor and must be the first line (the safe rule for exams).
- `super.method()` calls the parent version of a method.
- Java allows only one parent class.
- Constructors are not inherited.

## 3. Example
```java
public class Main {
    static class Account {
        String number;
        Account(String number) { this.number = number; }
        void show() { System.out.println("Number: " + number); }
    }

    static class SavingsAccount extends Account {
        SavingsAccount(String number) { super(number); }

        @Override
        void show() {
            super.show();
            System.out.println("Type: Savings");
        }
    }

    public static void main(String[] args) {
        new SavingsAccount("101").show();
    }
}
```

**Output:**
```
Number: 101
Type: Savings
```

## 4. In my code
[SavingsAccount.java](../OOP_Assignment2/src/com/smartbank/savings/SavingsAccount.java): `SavingsAccount extends BankAccount` and passes its values up with `super`.

## 5. Common mistakes
- Forgetting `super(...)` when the parent has no empty constructor.
- Using inheritance when one object only **has** another.

## 6. Exam questions
**Q1. What does super do?**

It refers to the parent part of the object: its constructor or methods.

**Q2. Does Java support multiple inheritance of classes?**

No. A class extends one class, but can implement many interfaces.

