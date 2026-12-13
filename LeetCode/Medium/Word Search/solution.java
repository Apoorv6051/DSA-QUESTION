
class Solution {

    // Four possible directions: Down, Up, Right, Left
    int[][] direction = {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1}
    };

     boolean find(char[][] board, int i, int j, int idx, String word) {

        int m = board.length;
        int n = board[0].length;

        // Base case: entire word has been found
        if (idx == word.length()) {
            return true;
        }

        // Boundary and visited cell check
        if (i < 0 || j < 0 || i >= m || j >= n || board[i][j] == '&') {
            return false;
        }

        // Character doesn't match
        if (board[i][j] != word.charAt(idx)) {
            return false;
        }

        // Mark current cell as visited
        char temp = board[i][j];
        board[i][j] = '&';

        // Explore all four directions
        for (int[] dir : direction) {

            int new_i = i + dir[0];
            int new_j = j + dir[1];

            if (find(board, new_i, new_j, idx + 1, word)) {

                board[i][j] = temp; // Restore character
                return true;
            }
        }

        // Backtracking: restore original character
        board[i][j] = temp;

        return false;
    }

    public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (board[i][j] == word.charAt(0) &&
                    find(board, i, j, 0, word)) {

                    return true;
                }
            }
        }

        return false;
    }
}
