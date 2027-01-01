
class Solution {

    public boolean search(int i, int a, int b, char[][] board, String word, boolean[][] check) {

        if (i == word.length()) {
            return true;
        }

        // Down
        if (a + 1 < board.length && !check[a + 1][b]) {
            if (board[a + 1][b] == word.charAt(i)) {
                check[a + 1][b] = true;
                if (search(i + 1, a + 1, b, board, word, check)) {
                    return true;
                }
                check[a + 1][b] = false;
            }
        }

        // Right
        if (b + 1 < board[0].length && !check[a][b + 1]) {
            if (board[a][b + 1] == word.charAt(i)) {
                check[a][b + 1] = true;
                if (search(i + 1, a, b + 1, board, word, check)) {
                    return true;
                }
                check[a][b + 1] = false;
            }
        }

        // Left
        if (b > 0 && !check[a][b - 1]) {
            if (board[a][b - 1] == word.charAt(i)) {
                check[a][b - 1] = true;
                if (search(i + 1, a, b - 1, board, word, check)) {
                    return true;
                }
                check[a][b - 1] = false;
            }
        }

        // Up
        if (a > 0 && !check[a - 1][b]) {
            if (board[a - 1][b] == word.charAt(i)) {
                check[a - 1][b] = true;
                if (search(i + 1, a - 1, b, board, word, check)) {
                    return true;
                }
                check[a - 1][b] = false;
            }
        }

        return false;
    }

    public boolean exist(char[][] board, String word) {

        boolean[][] check = new boolean[board.length][board[0].length];

        for (int a = 0; a < board.length; a++) {
            for (int b = 0; b < board[0].length; b++) {

                if (board[a][b] == word.charAt(0)) {

                    check[a][b] = true;

                    if (search(1, a, b, board, word, check)) {
                        return true;
                    }

                    check[a][b] = false;
                }
            }
        }

        return false;
    }
}
