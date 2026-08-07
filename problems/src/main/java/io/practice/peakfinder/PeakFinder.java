package io.practice.peakfinder;

// linear time soln
// boundary check: 0 -> 1, n-1 -> n-2
// returns index where peak found
class PeakFinder {
    static int peakFinder(int[] arr) {
        if(arr.length < 1) return -1;
        if(arr.length < 2 || arr[0] >= arr[1]) return 0;
        if(arr[arr.length-1] >= arr[arr.length-2]) return arr.length-1;
        for(int i=1; i<arr.length-1; i++) {
            if(arr[i] >= arr[i-1] && arr[i] >= arr[i+1]) return i;
        }
        return -1;
    }

    // informal proof that binary search will always find a peak:
    /**
 * The argument seems to be that every int that is inserted into
 * a non-empty array has 3 choices: < x, > x or == x.
 *
 * So, if x > n where x is inserted after n,
 * consider y which is also being inserted.
 * Then y effectively has 4 choices.
 *
 * If y chooses to insert after x but before n, it can
 * either be greater than n, greater than x but less than n,
 * less than x, or equal to x or n.
 *
 * If y chooses the first option where it is inserted after
 * x with value x, y is peak. If not, then per option 2,
 * n is peak considering n as the end boundary.
 *
 * Per option 3, x will be peak as x > y. And per option 4,
 * either x or n could be peak considering they are both
 * in their boundaries.
 *
 * Hence, it is proved that at least one such peak will always exist.
 *
 * So, the reason that binary search works here even if
 * the array is not sorted is because for any arr[mid],
 * the direction to pick changes to right if arr[mid] < arr[mid+1],
 * since the subarray from mid+1 to n either keeps strictly increasing
 * or at some index becomes non-increasing. If it is strictly increasing,
 * then the rightmost boundary is the peak otherwise the turnpoint is the
 * peak which can sit anywhere b/w mid+1 to n.
 * Vice versa argument can be made for arr[mid] < arr[mid-1]. 
 */

    static int logarithmicPeakFinder(int[] arr) {
        if(arr.length < 1) return -1;
        if(arr.length < 2 || arr[0] >= arr[1]) return 0;
        if(arr[arr.length-1] >= arr[arr.length-2]) return arr.length-1;

        int l=1, r=arr.length-2, mid=0;
        while(l <= r) {
            mid=l+(r-l)/2;
            if(arr[mid] < arr[mid-1]) {
                r=mid-1;
            }
            else if(arr[mid] < arr[mid+1]) {
                l=mid+1;
            }
            else {
                break;
            }
        }
        return mid;
    }
}
