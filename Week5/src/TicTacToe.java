import java.util.Scanner;

public class TicTacToe {
    private char[][] board; // กระดานเกมขนาด 3x3
    private char currentPlayer; // ผู้เล่นปัจจุบัน ('X' หรือ 'O')

    // Constructor: กำหนดค่าเริ่มต้นให้กับกระดาน
    public TicTacToe() {
        board = new char[3][3]; // กำหนดขนาดของกระดาน
        currentPlayer = 'X'; // เริ่มต้นให้ X เล่นก่อน
        initializeBoard(); // เรียกใช้เมธอดเพื่อเคลียร์กระดาน
    }

    // เมธอดสำหรับตั้งค่ากระดานเริ่มต้น (ใส่ช่องว่าง)
    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-'; // กำหนดให้เป็นช่องว่าง
            }
        }
    }

    // แสดงกระดานเกม
    public void printBoard() {
        System.out.println("Current Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // เช็คว่าช่องว่างนั้นว่างหรือไม่
    public boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false; // ยังมีที่ว่างให้เล่น
                }
            }
        }
        return true; // กระดานเต็ม
    }

    // ตรวจสอบว่ามีผู้ชนะหรือไม่
    public boolean checkWinner() {
        // ตรวจสอบแถวและคอลัมน์
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer)
                return true; // ชนะในแถว
            if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)
                return true; // ชนะในคอลัมน์
        }

        // ตรวจสอบแนวทแยง
        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer)
            return true; // ชนะในแนวทแยงซ้ายไปขวา
        else if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer)
            return true; // ชนะในแนวทแยงขวาไปซ้าย

        return false; // ยังไม่มีผู้ชนะ
    }

    // วางหมากลงกระดาน
    public boolean placeMark(int row, int col) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-') {
            board[row][col] = currentPlayer;
            return true;
        }
        return false;
    }

    // เปลี่ยนผู้เล่น
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // เมธอดหลักสำหรับเล่นเกม
    public void playGame() {
        Scanner scanner = new Scanner(System.in);
        boolean gameRunning = true;

        while (gameRunning) {
            printBoard();
            System.out.println("Player " + currentPlayer + ", enter row and column (0-2): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (placeMark(row, col)) {
                if (checkWinner()) {
                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameRunning = false;
                } else if (isBoardFull()) {
                    printBoard();
                    System.out.println("It's a tie!");
                    gameRunning = false;
                } else {
                    switchPlayer();
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
        scanner.close();
    }
}
