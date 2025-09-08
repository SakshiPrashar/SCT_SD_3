import javax.swing.*;
import java.awt.*;

public class SudokuSolverGUI {
    private static final int SIZE = 9;
    private JTextField[][] cells = new JTextField[SIZE][SIZE];

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SudokuSolverGUI().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("🧩 Sudoku Solver");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 550);
        frame.setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel(new GridLayout(SIZE, SIZE));
        Font font = new Font("SansSerif", Font.BOLD, 20);

        // Create Sudoku grid
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col] = new JTextField();
                cells[row][col].setHorizontalAlignment(JTextField.CENTER);
                cells[row][col].setFont(font);
                cells[row][col].setBackground(new Color(237, 242, 244));
                gridPanel.add(cells[row][col]);
            }
        }

        // Solve button
        JButton solveButton = new JButton("Solve");
        solveButton.setBackground(new Color(43, 147, 72)); // green
        solveButton.setForeground(Color.WHITE);
        solveButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        solveButton.addActionListener(e -> solveSudoku());

        // Clear button
        JButton clearButton = new JButton("Clear");
        clearButton.setBackground(new Color(239, 35, 60)); // red
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        clearButton.addActionListener(e -> clearGrid());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(solveButton);
        buttonPanel.add(clearButton);

        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private void solveSudoku() {
        int[][] board = getGrid();

        if (board == null) return; // Stop if invalid input detected

        if (solve(board)) {
            setGrid(board);
            System.out.println("Solved Sudoku:");
            printBoard(board);  // Print to console
        } else {
            JOptionPane.showMessageDialog(null, "This Sudoku puzzle cannot be solved.", "No Solution", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int[][] getGrid() {
        int[][] board = new int[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                String text = cells[row][col].getText().trim();
                try {
                    if (text.isEmpty()) {
                        board[row][col] = 0;
                    } else {
                        int num = Integer.parseInt(text);
                        if (num < 1 || num > 9) {
                            throw new NumberFormatException();
                        }
                        board[row][col] = num;
                    }
                } catch (NumberFormatException ex) {
                 JOptionPane.showMessageDialog(null, "Invalid input at cell (" + (row+1) + "," + (col+1) + "). Enter only 1-9 or leave blank.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return null; // Stop solving if invalid input found
            }
            }
        }
        return board;
    }

    private void setGrid(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col].setText(board[row][col] == 0 ? "" : String.valueOf(board[row][col]));
            }
        }
    }

    private void clearGrid() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col].setText("");
            }
        }
    }

    private boolean solve(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
            if (board[row][col] == 0) {
                for (int num = 1; num <= 9; num++) {
                if (isSafe(board, row, col, num)) {
                    board[row][col] = num;
                    if (solve(board)) return true;
                    board[row][col] = 0;
                    }
                    }
                 return false;
            }
            }
        }
        return true;
    }

    private boolean isSafe(int[][] board, int row, int col, int num) {
        for (int x = 0; x < SIZE; x++) {
            if (board[row][x] == num || board[x][col] == num) return false;
        }

        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == num) return false;
            }
        }
        return true;
    }

    private void printBoard(int[][] board) {
        System.out.println("---------------------");
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (c % 3 == 0) System.out.print("| ");
                System.out.print(board[r][c] + " ");
            }
            System.out.println("|");
            if ((r + 1) % 3 == 0) System.out.println("---------------------");
        }
    }
}
