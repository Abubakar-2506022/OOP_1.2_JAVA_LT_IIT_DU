# 📖 `static final` (constant)

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** Shobar jonno ektai value, ja kokhono bodlay na.

## 1. Definition
A **static final** field is a **constant**: one shared copy that never changes.

## 2. Key points
- Named in CAPITAL_LETTERS.
- Belongs to the class.
- Cannot be reassigned.
- Removes unexplained "magic numbers".
- To change a rule, edit one line.

## 3. Example
```java
public class Main {
    static final double CHARGE_PER_1000 = 18.50;

    public static void main(String[] args) {
        double amount = 2000;
        double charge = amount * CHARGE_PER_1000 / 1000;
        System.out.println("Charge: " + charge);
    }
}
```

**Output:**
```
Charge: 37.0
```

## 4. In my code
[CashOut.java](../OOP_3Bkash_WalletProject/src/com/wallet/service/CashOut.java): `CHARGE_PER_1000` is the practice cash out charge.

## 5. Common mistakes
- Writing the same number in many places instead of one constant.

## 6. Exam questions
**Q1. Why use static final together?**

`static` gives one shared copy; `final` keeps it from changing.

