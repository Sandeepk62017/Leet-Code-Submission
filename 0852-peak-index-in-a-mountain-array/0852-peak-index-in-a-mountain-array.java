class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int lo=1,hi=n-2; // first or last element  pick ho hi nehi sakta is liya 1 index ho sakta hai
          while(lo <= hi){
            int mid=(lo+hi)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                return mid;
            }
            else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){ // increasing order me hai
                lo=mid+1;
            }
            else{
                hi=mid-1;
            }
        }
        return 243232;
        
    }
}



