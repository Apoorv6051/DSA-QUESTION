
class Solution {

    int[][] direction = {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1}
    };

    boolean find(char[][] board, int i, int j, int idx, String word) {

        int m = board.length;
        int n = board[0].length;

        if (idx == word.length()) {
            return true;
        }

        if (i < 0 || j < 0 || i >= m || j >= n || board[i][j] == '&') {
            return false;
        }

        if (board[i][j] != word.charAt(idx)) {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '&';

        for (int[] dir : direction) {

            int new_i = i + dir[0];
            int new_j = j + dir[1];

            if (find(board, new_i, new_j, idx + 1, word)) {
                board[i][j] = temp;
                return true;
            }
        }

        board[i][j] = temp;

        return false;
    }

    static public boolean isWordExist(char[][] mat, String word) {

        Solution obj = new Solution();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {

                if (mat[i][j] == word.charAt(0) &&
                    obj.find(mat, i, j, 0, word)) {
                    return true;
                }
            }
        }

        return false;
    }
}
