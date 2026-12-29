class Solution {
    public boolean isValidSudoku(char[][] board) {

        for (int i = 0; i < 9; i++) {
            Set<Character> st = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') continue;
                if (st.contains(board[i][j])) return false;
                st.add(board[i][j]);
            }
        }
        for (int j = 0; j < 9; j++) {
            Set<Character> st = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                if (board[i][j] == '.') continue;
                if (st.contains(board[i][j])) return false;
                st.add(board[i][j]);
            }
        }
        
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                Set<Character> st = new HashSet<>();
                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {
                        if (board[i][j] == '.') continue;
                        if (st.contains(board[i][j])) return false;
                        st.add(board[i][j]);
                    }
                }
            }
        }
        return true;

    }
}


// class Solution {
//     public boolean isValidSudoku(char[][] board) {
//          boolean[][] rows = new boolean[9][9];
//          boolean[][] cols = new boolean[9][9];
//          boolean[][] grids = new boolean[9][9];
//          for(int i=0;i<9;i++){
//             for(int j=0;j<9;j++){
//                 if(board[i][j]=='.'){
//                     continue;
//                 }
//                 int n = board[i][j]-'1';
//                 if(rows[i][n] || cols[j][n] ||  grids[(i/3)*3+(j/3)][n]){
//                     return false;
//                 }
//                 rows[i][n]=true;
//                 cols[j][n]=true;
//                 grids[(i/3)*3+(j/3)][n]=true;

//             }
//          }
//          return true;
//     }
// }