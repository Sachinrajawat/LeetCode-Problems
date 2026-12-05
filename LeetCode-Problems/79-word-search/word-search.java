class Solution {
    public boolean solve(char[][] board, String word, int i, int j, int idx){
        if(idx>=word.length()) return true;
        if(i<0 || i>=board.length || j<0 || j>=board[0].length) return false;
        if(board[i][j]!=word.charAt(idx)) return false;
        board[i][j]=' ';
        boolean left=solve(board, word, i, j-1, idx+1);
        boolean right=solve(board, word, i, j+1, idx+1);
        boolean top=solve(board, word, i-1, j, idx+1);
        boolean down=solve(board, word, i+1, j, idx+1);
        board[i][j]=word.charAt(idx);
        return left || right||top||down;
    }
    public boolean exist(char[][] board, String word) {
        int m=board.length, n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(word.charAt(0)==board[i][j]){
                    if(solve(board, word, i, j, 0)) return true;
                }
            }
        }
        return false;
    }
}