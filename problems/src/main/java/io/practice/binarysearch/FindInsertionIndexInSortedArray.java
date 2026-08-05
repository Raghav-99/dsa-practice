package io.practice.binarysearch;

// p: given a sorted array find the index at which the value t will be inserted.
// note: this relates to understanding why bst is better at solving runway reservation problem
// constraint: 1 <= arr.length <= 10^9, t is +ve,0 or -ve. assume array can be resized

// done on 3/8/26. do it again someday. couldn't get the right pointer initial value right first time
class FindInsertionIndexInSortedArray {
    int findIndex(int[] arr, int t) {
        int l=0, r=arr.length;
        while(l < r) {
            int mid=l+(r-l)/2;
            if(t < arr[mid]) {
                r=mid;
            }
            else if(t >= arr[mid]) {
                l=mid+1;
            }
        }
        return l;
    }
}
