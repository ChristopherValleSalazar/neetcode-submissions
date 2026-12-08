class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        Set<Character>[] rows = new HashSet[9], cols = new HashSet[9], boxes = new HashSet[9];

        for(int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                char currCell = board[row][col];

                if(currCell == '.') {
                    continue;
                } 

                if(!(rows[row].add(currCell)) || !(cols[col].add(currCell))) {
                    return false; //violates no duplicates per column or row in the 9x9 board
                }

                int boxIndx = ((row / 3) * 3 + (col / 3));

                if(!(boxes[boxIndx].add(currCell))) {
                    return false; // vioaltes no duplicates per column or row in the 3x3 inner board
                }
            }
        }

        return true;

    }
}
