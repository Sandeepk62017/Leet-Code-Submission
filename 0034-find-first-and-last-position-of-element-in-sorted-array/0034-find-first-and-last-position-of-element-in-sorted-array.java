class Solution {
    public int[] searchRange(int[] nums, int tar) {
    int n= nums.length;
    int lo=0,hi=n-1;
    int first = -1;
    while(lo<=hi){
        int mid = (lo+hi)/2;
        if(nums[mid]==tar){
            first = mid;
            hi=mid-1;
            
        }
        else if(nums[mid]>tar){
            hi=mid-1;
        }
        else{
            lo=mid+1;
            
        }
    }
    //last occurance
    lo=0;
    hi=n-1;
    int last = -1;
    while(lo<=hi){
        
    int mid= (lo+hi)/2;
    
    if(nums[mid]==tar){
        last= mid;
        lo=mid+1;
        
    }
    else if(nums[mid]>tar){
        hi=mid-1;
    }
    else{
        lo=mid+1;
    }
    
    
    }
      return new int[]{first, last};
    

   
    }
    
     }

    
    

        

       