class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length,n=matrix[0].length;
        for(int i=0;i<m;i++){
            if(matrix[i][0]<=target && matrix[i][n-1]>=target){
                int low=0,high=n-1;
                while(low<=high){
                    int mid=low+(high-low)/2;
                    if(matrix[i][mid]==target){
                        return true;
                    }
                    if(matrix[i][mid]>target){
                        high=mid-1;
                    }else{
                        low=mid+1;
                    }
                }
            }
        }
        return false;
    }
}
