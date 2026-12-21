class Solution {
    public boolean searchMatrix(int[][] arr, int target) {
        int totalRow=arr.length;
        int totalCol=arr[0].length;
        int n = totalRow*totalCol;
        int lo=0;
        int hi=n-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            int rowIndex = mid/totalCol;
            int colIndex = mid%totalCol;
            if(arr[rowIndex][colIndex]==target){
                return true;
            }else if(arr[rowIndex][colIndex]>target){
                hi=mid-1;
            }else{
                lo=mid+1;
            }
        }
        return false;
        
    }
}