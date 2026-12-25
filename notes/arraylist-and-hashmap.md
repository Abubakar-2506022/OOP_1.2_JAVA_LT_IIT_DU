# 📖 `ArrayList` and `HashMap`

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** ArrayList holo barte thaka list. HashMap holo key diye khoja.

## 1. Definition
**Collections** store many objects. `ArrayList` keeps them in order; `HashMap` stores key and value pairs.

## 2. Key points
- `ArrayList`: `add`, `get`, `set`, `remove`, `size`.
- Positions start at 0.
- `HashMap`: `put`, `get`, `containsKey`, `remove`.
- Keys are unique; `put` with an old key replaces the value.
- Use `Integer` and `Double`, not `int` and `double`, inside `< >`.

## 3. Example
```java
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> history = new ArrayList<>();
        history.add("Deposit");
        history.add("Cash Out");
        System.out.println(history.get(0) + " " + history.size());

        HashMap<String, Integer> balance = new HashMap<>();
        balance.put("017", 500);
        System.out.println(balance.get("017"));
        System.out.println(balance.containsKey("018"));
    }
}
```

**Output:**
```
Deposit 2
500
false
```

## 4. In my code
[WalletStore.java](../OOP_3Bkash_WalletProject/src/com/wallet/service/WalletStore.java): A `HashMap` finds accounts by mobile number; an `ArrayList` keeps pending money.

## 5. Common mistakes
- Using `get(size())`, which is out of range.
- Forgetting that `map.get` gives `null` for a missing key.

## 6. Exam questions
**Q1. When would you choose HashMap over ArrayList?**

When you search by a unique key, such as a mobile number.

