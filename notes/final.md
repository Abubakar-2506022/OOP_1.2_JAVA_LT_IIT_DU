# 📖 `final`

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** final mane ekbar set korle ar bodlano jay na.

## 1. Definition
**final** means "cannot be changed again".

## 2. Key points
- A `final` variable can be assigned only once.
- A `final` field must get its value by the end of the constructor.
- A `final` method cannot be overridden.
- A `final` class cannot be extended.
- A `final` list cannot be replaced, but items can still be added.

## 3. Example
```java
import java.util.ArrayList;

public class Main {
    static class Account {
        private final String number;
        private final ArrayList<String> history = new ArrayList<>();

        Account(String number) { this.number = number; }

        void show() {
            history.add("Opened");   // allowed
            System.out.println(number + " " + history);
        }
    }

    public static void main(String[] args) {
        new Account("017").show();
    }
}
```

**Output:**
```
017 [Opened]
```

## 4. In my code
[Account.java](../OOP_3Bkash_WalletProject/src/com/wallet/model/Account.java): `number`, `name`, `nid` and `history` are `final`.

## 5. Common mistakes
- Thinking a `final` list cannot be changed inside.
- Trying to assign a `final` variable a second time.

## 6. Exam questions
**Q1. final vs finally?**

`final` stops change. `finally` is a block that runs after `try`.

