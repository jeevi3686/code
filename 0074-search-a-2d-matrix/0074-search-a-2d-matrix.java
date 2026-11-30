class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m =matrix.length;
        int n=matrix[0].length;

        int low=0;
        int high=(m*n)-1;
        int res=-1;

        while(low<=high){
            int guess=low+(high-low)/2;

            int m1=guess/n;
            int n1=guess%n;

            if(matrix[m1][n1]==target){
                return true;

            }
            

            if(matrix[m1][n1]<target){
                low=guess+1;
            }
            else{
                high=guess-1;
            }
            
        }
        return false;
    }
}