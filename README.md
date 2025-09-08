# 🧩 Sudoku Solver - Java Swing GUI

A Java program that solves Sudoku puzzles using a **backtracking algorithm** and provides an easy-to-use GUI built with **Swing**.

---

## 🖥️ Features

- Interactive 9x9 Sudoku grid for input  
- Solves valid puzzles using **backtracking**  
- Input validation: only numbers 1–9 allowed  
- One-click **Solve** and **Clear** buttons  
- Prints the solved Sudoku to the console  

---

## 🚀 How to Run

1. Clone the repository or download the Java file.  
2. Ensure you have **Java JDK 8 or above** installed.  
3. Compile the Java program: javac SudokuSolverGUI.java
4. Run the program : java SudokuSolverGUI
   
---

## 📝 How to Use

- Enter numbers **1–9** in any cells of the 9x9 Sudoku grid to input a puzzle.  
- Leave cells blank for unknown numbers.  
- Click **Solve** to automatically fill in the missing numbers using the backtracking algorithm.  
- Click **Clear** to reset the entire grid.  
- Invalid inputs (letters, symbols, or numbers outside 1–9) will show an error popup.  
- The solved Sudoku is also printed in the **console**.

---

## 📸 Screenshot

![Sudoku Solver GUI](image/image.jpg)  
*Interactive 9x9 Sudoku grid with Solve and Clear buttons.*

---

## 🧠 How It Works

- Uses a **recursive backtracking algorithm** to fill missing numbers.  
- Checks **row**, **column**, and **3x3 box constraints**.  
- Validates user input to prevent invalid numbers or characters.  
- Updates the GUI dynamically when solved.  

---

**File Structure**
SudokuSolver/
├─ image/
│   └─ image.png      
├─ .gitignore
├─ SudokuSolverGUI.java
├─ SudokuSolverGUI.class
├─ README.md

---

## 🛠️ Requirements

- Java JDK 8 or above  
- No additional libraries required  

---

## 🤝 Contributing

Feel free to fork the repository and suggest improvements or additional features.


