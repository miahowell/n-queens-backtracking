public class NQueens {

    static int N;

    public static void main(String[] args) {
        System.out.println("Program started");

        N = 4; //value for board size
        int[][] board = new int[N][N];

        if (solveNQueens(board, 0)) {
            printBoard(board);
        } else {
            System.out.println("No solution exists.");
        }
    }

    public static boolean solveNQueens(int[][] board, int row) {
        //base case: all queens placed
        if (row == N) {
            return true;
        }

        //place queen in each column
        for (int col = 0; col < N; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 1; // Place queen

                //recur for next row
                if (solveNQueens(board, row + 1)) {
                    return true;
                }

                //backtrack
                board[row][col] = 0;
            }
        }

        return false;
    }

    public static boolean isSafe(int[][] board, int row, int col) {
        //check same column above
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) return false;
        }

        //check upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) return false;
        }

        //check upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < N; i--, j++) {
            if (board[i][j] == 1) return false;
        }

        return true;
    }

    public static void printBoard(int[][] board) {
        System.out.println("Solution:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
