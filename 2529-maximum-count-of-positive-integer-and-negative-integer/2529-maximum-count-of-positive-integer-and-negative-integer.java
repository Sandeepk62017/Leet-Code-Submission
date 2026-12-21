class Solution {
    public int maximumCount(int[] arr) {
        int n = arr.length;
        int lo = 0;
        int hi = n - 1;
        int neg = 0;
        int pos = 0;
      // Negative count
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (arr[mid] < 0) {
                neg = mid + 1;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
       // Positive count
        lo = 0;
        hi = n - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (arr[mid] > 0) {
                 pos = n - mid;
                 hi = mid - 1;

            } else {
                lo = mid + 1;
            }
        }

        return Math.max(neg, pos);
    }
}

