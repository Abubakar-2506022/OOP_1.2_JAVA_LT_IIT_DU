# 📖 Polymorphism

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Ek naam, onek rokom kaj.

## 1. Definition
**Polymorphism** means "many forms". A parent type variable can hold any child, and the child's method runs.

## 2. Key points
- **Overriding**: a child rewrites a parent method. Chosen while the program runs.
- **Overloading**: same method name, different parameters. Chosen at compile time.
- `@Override` lets Java check your spelling.
- One list of the parent type can hold all children.
- New children can be added without changing the loop.

## 3. Example
```java
public class Main {
    static class Service {
        void run() { System.out.println("Service"); }
    }
    static class CashOut extends Service {
        @Override void run() { System.out.println("Cash Out"); }
    }
    static class Payment extends Service {
        @Override void run() { System.out.println("Payment"); }
    }

    public static void main(String[] args) {
        Service[] list = { new CashOut(), new Payment() };
        for (Service s : list) {
            s.run();
        }
    }
}
```

**Output:**
```
Cash Out
Payment
```

## 4. In my code
[Service.java](../OOP_3Bkash_WalletProject/src/com/wallet/service/Service.java): Every menu option is a `Service`. `Main` calls `run` without knowing which child it is.

## 5. Common mistakes
- Confusing overriding with overloading.
- Making the child method weaker in access than the parent method.

## 6. Exam questions
**Q1. What is runtime polymorphism?**

The overridden method is chosen by the real object, not by the variable type.

