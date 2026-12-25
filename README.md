<div align="center">

# ☕ OOP with Java (Level 1.2)

**IIT, University of Dhaka** · Course repository and progress tracker

</div>

---

<details open>
<summary><b>📚 ASSIGNMENTS</b></summary>

| # | Assignment | Topics | Status | Last change | Open |
|:-:|------------|--------|:------:|:-----------:|:----:|
| 01 | Bank Account | Class, object, GUI | ✅ Done | 21/12/2026 | [📁 Folder](OOP_Assignment1/) |
| 02 | SmartBank | Packages, inheritance, access modifiers | ✅ Done | 23/12/2026 | [📁 Folder](OOP_Assignment2/) |
| 03 | Wallet Project (bKash practice) | Abstract class, polymorphism, exceptions, collections | ✅ Done | 25/12/2026 | [📁 Folder](OOP_3Bkash_WalletProject/) |

</details>

<details>
<summary><b>🔎 FIND BY TOPIC</b></summary>

| Topic | Description | File |
|-------|-------------|------|
| Class and constructor | A class is a design; an object is made from it.<br>A constructor sets the first values.<br>It has the class name and no return type.<br>Code: `class Account { Account(String n) { name = n; } }`<br>Create: `new Account("Abu")`<br>[📖 Read details](notes/class-and-constructor.md) | [BankAccount.java](OOP_Assignment1/BankAccount.java) |
| GUI | GUI means windows and buttons, not only text.<br>`JOptionPane` shows simple input and message boxes.<br>`JFrame` makes a full window.<br>Code: `String s = JOptionPane.showInputDialog("Name");`<br>Import: `javax.swing.*`<br>[📖 Read details](notes/gui.md) | [AccountManagement_UI.java](OOP_Assignment1/AccountManagement_UI.java) |
| `private`, `protected` | They control who can use a field or method.<br>`private`: only the same class.<br>`protected`: same package and child classes.<br>Code: `private int pin;`<br>Code: `protected double rate;`<br>[📖 Read details](notes/access-modifiers.md) | [BankAccount.java](OOP_Assignment2/src/com/smartbank/account/BankAccount.java) |
| `extends`, `super` | A child class gets the parent's features.<br>Use it when "B is a A".<br>`super(...)` calls the parent's constructor.<br>Code: `class SavingsAccount extends BankAccount`<br>Inside the constructor: `super(number, name);`<br>[📖 Read details](notes/inheritance-and-super.md) | [SavingsAccount.java](OOP_Assignment2/src/com/smartbank/savings/SavingsAccount.java) |
| Abstract class | A parent that cannot be created directly.<br>It holds what all children share.<br>An abstract method has no body.<br>Each child must write it.<br>Code: `abstract class Account { abstract String type(); }`<br>[📖 Read details](notes/abstract-class.md) | [Account.java](OOP_3Bkash_WalletProject/src/com/wallet/model/Account.java) |
| Polymorphism | One parent type, many forms.<br>The same method call does different work.<br>The child's version runs.<br>Code: `Service s = new CashOut();`<br>Then: `s.run(user, store, input);`<br>[📖 Read details](notes/polymorphism.md) | [Service.java](OOP_3Bkash_WalletProject/src/com/wallet/service/Service.java), [Main.java](OOP_3Bkash_WalletProject/src/com/wallet/app/Main.java) |
| Custom exception | Our own error type for a broken rule.<br>Make it by extending `Exception`.<br>`throw` raises it; `catch` handles it.<br>Code: `class WalletException extends Exception`<br>Use: `throw new WalletException("Wrong PIN");`<br>[📖 Read details](notes/custom-exception.md) | [WalletException.java](OOP_3Bkash_WalletProject/src/com/wallet/exception/WalletException.java) |
| `ArrayList`, `HashMap` | `ArrayList` is a list that grows.<br>`HashMap` finds a value by its key.<br>Here the key is the mobile number.<br>Code: `list.add(item);`<br>Code: `map.put(number, account); map.get(number);`<br>[📖 Read details](notes/arraylist-and-hashmap.md) | [WalletStore.java](OOP_3Bkash_WalletProject/src/com/wallet/service/WalletStore.java) |
| `enum` | A fixed list of named choices.<br>It prevents spelling mistakes.<br>Only the listed values are allowed.<br>Code: `enum TxnType { SEND_MONEY, CASH_OUT }`<br>Use: `TxnType.CASH_OUT`<br>[📖 Read details](notes/enum.md) | [TxnType.java](OOP_3Bkash_WalletProject/src/com/wallet/model/TxnType.java) |
| `static` | Belongs to the class.<br>One copy shared by all objects.<br>No object is needed.<br>Code: `static int count;`<br>[📖 Read details](notes/static.md) | [WalletStore.java](OOP_3Bkash_WalletProject/src/com/wallet/service/WalletStore.java) |
| Non-static (instance) | Belongs to an object.<br>Each object has its own copy.<br>Used through an object.<br>Code: `double balance;`<br>[📖 Read details](notes/non-static.md) | [Account.java](OOP_3Bkash_WalletProject/src/com/wallet/model/Account.java) |
| `final` | Can be assigned only once.<br>A final method cannot be overridden.<br>A final class cannot be extended.<br>Code: `final String number;`<br>[📖 Read details](notes/final.md) | [Account.java](OOP_3Bkash_WalletProject/src/com/wallet/model/Account.java) |
| `static final` (constant) | A constant for the whole class.<br>Shared and never changes.<br>Named in capital letters.<br>Code: `static final int MAX = 3;`<br>[📖 Read details](notes/static-final.md) | [CashOut.java](OOP_3Bkash_WalletProject/src/com/wallet/service/CashOut.java) |

</details>

---

<div align="center">

*Last updated: 25/12/2026*

</div>

<!--
NEW TOPIC row: | Topic | line 1<br>line 2<br>[📖 Read details](notes/name.md) | [File.java](path) |

NEW ASSIGNMENT 
| 04 | Title | Topics | ⏳ Working | DD/MM/YYYY | [📁 Folder](OOP_Assignment4/) |
Then change "Last updated".
-->
