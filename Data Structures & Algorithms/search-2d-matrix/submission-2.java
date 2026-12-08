class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

            int rows = matrix.length;
    int cols = matrix[0].length;
    int left = 0;
    int right = rows * cols - 1;
    while (left <= right) {
        int mid = (left + right) / 2;
        int value = matrix[mid / cols][mid % cols];
        if (value < target) {
            left = mid + 1;
        } else if (value > target) {
            right = mid - 1;
        } else {
            return true;
        }
    }
    return false;





        
        // for(int i = 0; i < matrix.length; i++) {
        //     for(int left = 0; left < matrix[i].length; left++) {
        //     int right = matrix[i].length - 1;
            
        //         while(left <= right) {
        //             int mid = (right + left) / 2;
        //             if(matrix[i][mid] < target) {
        //                 left = mid + 1;
        //             } else if(matrix[i][mid] > target) {
        //                 right = mid - 1;
        //             } else {
        //                 return true;
        //             }
        //         }
        //     }
        // }

        // return false;

    }
}
