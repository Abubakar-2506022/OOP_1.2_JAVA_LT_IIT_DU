# 📖 Abstract class

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Emon parent jar nijer object banano jay na.

## 1. Definition
An **abstract class** is an incomplete parent. It holds common things and leaves some methods for the children.

## 2. Key points
- It is declared with `abstract`.
- You cannot write `new` for it.
- An abstract method has no body.
- A normal child class must write all abstract methods.
- It can also have fields, constructors and normal methods.

## 3. Example
```java
public class Main {
    static abstract class Account {
        abstract String type();

        void show() { System.out.println("I am " + type()); }
    }

    static class Agent extends Account {
        String type() { return "Agent"; }
    }

    public static void main(String[] args) {
        Account a = new Agent();
        a.show();
    }
}
```

**Output:**
```
I am Agent
```

## 4. In my code
[Account.java](../OOP_3Bkash_WalletProject/src/com/wallet/model/Account.java): `Account` is abstract. Personal, Agent and Merchant each write `type()`.

## 5. Common mistakes
- Writing a body for an abstract method.
- Trying `new Account()`.

## 6. Exam questions
**Q1. Can an abstract class have a constructor?**

Yes. Child classes call it with `super(...)`.

**Q2. Abstract class vs interface?**

A class extends one abstract class, which can hold object fields. It can implement many interfaces, which cannot.

