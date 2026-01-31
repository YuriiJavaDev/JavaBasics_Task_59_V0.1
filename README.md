# Password Finder (JavaBasics_Task_59_V0.1)

## 📖 Description
This project simulates a brute-force search for a "perfect password" consisting of two numbers. It employs **nested for-loops** to iterate through possible combinations and utilizes an early exit strategy once the target condition (sum equals 13) is met.

## 📋 Requirements Compliance
Task 59:
**Find the first pair of integers (1-10) whose sum is 13 and exit immediately.**

**Requirements:**
- Use two nested `for` loops ranging from 1 to 10.
- Implement a condition `if (i + j == 13)`.
- Print the found pair in the specified format: `Password found: i=..., j=...`.
- Use `return` to stop the entire process after the first match.

## 🚀 Architectural Stack
- **Algorithm Efficiency**: Early exit to prevent unnecessary iterations ($O(N^2)$ worst case, but optimized here).
- **Control Flow**: Using `return` as a powerful tool to break out of multiple loop levels.

## 🏗️ Implementation Details
- **The Search Space**: Theoretically, there are $10 \times 10 = 100$ combinations.
- **Optimization**: Instead of checking all 100 pairs, the `return` statement ensures the program stops at the very first success (which will be `i=3, j=10`).
- **Alternative**: While `break` only exits the innermost loop, `return` exits the `main` method entirely, which is the most efficient way to fulfill the "immediate termination" requirement.

## 📋 Expected result
```text
Password found: i=3, j=10
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── PasswordFinder.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class PasswordFinder {
    public static void main(String[] args) {
 
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                if (i + j == 13) {
                    System.out.println("Password found: i=" + i + ", j=" + j);

                    return;
                }
            }
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
