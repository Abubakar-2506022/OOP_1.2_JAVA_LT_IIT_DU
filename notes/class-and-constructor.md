# 📖 Class and constructor

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Class holo form er design, object holo puron kora form.

## 1. Definition
A **class** is a blueprint with data (fields) and actions (methods). An **object** is a real thing made from it. A **constructor** runs when the object is created and sets its first values.

## 2. Key points
- A constructor has the same name as the class.
- It has no return type, not even `void`.
- `new` creates the object and calls the constructor.
- `this.name` means the field of this object.
- If you write no constructor, Java gives an empty one.

## 3. Example
```java
public class Main {
    static class Account {
        String name;
        double balance;

        Account(String name, double balance) {
            this.name = name;
            this.balance = balance;
        }
    }

    public static void main(String[] args) {
        Account a = new Account("Abu", 500);
        System.out.println(a.name + " " + a.balance);
    }
}
```

**Output:**
```
Abu 500.0
```

## 4. In my code
[BankAccount.java](../OOP_Assignment1/BankAccount.java): `BankAccount` has a constructor that sets the ID, name, gender and balance.

## 5. Common mistakes
- Writing `void` before a constructor turns it into a normal method.
- Writing `name = name;` instead of `this.name = name;`.

## 6. Exam questions
**Q1. What is the difference between a class and an object?**

A class is the design. An object is one instance made from that design.

**Q2. Can a constructor be overloaded?**

Yes. A class can have several constructors with different parameters.

