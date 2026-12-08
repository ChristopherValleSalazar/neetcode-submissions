class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        for(int i = 0; i < matrix.length; i++) {
            for(int left = 0; left < matrix[i].length; left++) {
            int right = matrix[i].length - 1;
            
                while(left <= right) {
                    int mid = (right + left) / 2;
                    if(matrix[i][mid] < target) {
                        left = mid + 1;
                    } else if(matrix[i][mid] > target) {
                        right = mid - 1;
                    } else {
                        return true;
                    }
                }
            }
        }

        return false;

    }
}
