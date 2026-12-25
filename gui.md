# 📖 GUI

[⬅ Back to main page](../README.md)

> **সহজ কথায়:** GUI mane button, box, window diye program chalano.

## 1. Definition
A **GUI** (Graphical User Interface) lets the user work with windows and buttons instead of typing in a console.

## 2. Key points
- `JOptionPane` gives ready-made input and message boxes.
- `JFrame` is a window.
- `JButton` is a button and `JTextField` is a text box.
- An `ActionListener` runs code when a button is clicked.
- Input from a box is text, so convert numbers with `Integer.parseInt`.

## 3. Example
```java
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("Enter your name:");
        JOptionPane.showMessageDialog(null, "Hello " + name);
    }
}
```

**Result:** an input box appears, then a greeting box.

## 4. In my code
[AccountManagement_UI.java](../OOP_Assignment1/AccountManagement_UI.java): It takes the account details through dialog boxes and also has a window version.

## 5. Common mistakes
- Forgetting `import javax.swing.*;`.
- Using `parseInt` on empty or non-number text, which throws an exception.

## 6. Exam questions
**Q1. What is the difference between JOptionPane and JFrame?**

`JOptionPane` shows a simple pop-up. `JFrame` is a full window that you design yourself.

