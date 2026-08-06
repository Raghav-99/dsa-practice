package io.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Hello world!
 *
 */
public class MaxHeap 
{
    public static void main(String[] args) {
      // List<Integer> arr = new ArrayList<>(Arrays.asList(86, 91, 41, 98, 27, 33, 65, 40, 81, 11));
      // List<Integer> arr = new ArrayList<>(Arrays.asList(100, 40, 90, 10, 30, 80, 85, 5, 8, 20, 25, 70));
      List<Integer> arr = new ArrayList<>(Arrays.asList(100));
      buildMaxHeap(arr);
      // insert(arr,101);
      // insert(arr,-1);
      // insert(arr,45);
      remove(arr, 8);
    }
    
    static int extractMax(List<Integer> arr) {
      int v = arr.get(0);
      remove(arr,0);
      return v;
    }

    // imp observation: removing an arbitrary node could lead to either parent or child conflict
    // so siftup or siftdown accordingly 
    static void remove(List<Integer> arr, int k) {
      if(k < arr.size() && k >= 0)
      {
        int val = arr.get(k);
        swap(arr, k, arr.size()-1);
        arr.remove(arr.size()-1);
        if(arr.isEmpty()) return;

        if(k < arr.size() && arr.get(k) > arr.get((k-1)/2)) {
          siftUp(arr,k);
        }
        else if(k < arr.size()) {
          siftDown(arr, k);
        }
        Object[] ans = arr.toArray();
        System.out.println("heap valid? -: "+validMaxHeap(arr, new LinkedList<>(List.of(0))));
        System.out.println("After deleting "+val+" heap is: "+Arrays.toString(ans));
      }
    }
    static void siftDown(List<Integer> arr, int k) {
      if(k >= arr.size()/2) return;
      int maxi = k, l = 2*k+1, r = 2*k+2;
      if(l < arr.size() && arr.get(l) > arr.get(maxi)) {
        maxi = l;
      }
      if(r < arr.size() && arr.get(r) > arr.get(maxi)) {
        maxi = r;
      }
      if(maxi != k) {
        swap(arr, maxi, k);
        siftDown(arr, maxi);
      }
    }
    static void insert(List<Integer> arr, int val) {
      arr.add(val);
      siftUp(arr, arr.size()-1);
      System.out.println("heap valid? -: "+validMaxHeap(arr, new LinkedList<>(List.of(0))));
      Object[] ans = arr.toArray();
      System.out.println("After inserting "+val+" heap is: "+Arrays.toString(ans));
    }

    static void siftUp(List<Integer> arr, int i) {
      if(i <= 0) return;
      int p = (i-1)/2;
      if(arr.get(i) > arr.get(p)) {
        swap(arr, i, p);
        siftUp(arr, p);
      }
    }

    static void buildMaxHeap(List<Integer> arr) {
      for (int i = arr.size()/2-1; i>=0; i--) {
        heapify(arr,i,arr.size());
      }
      System.out.println("heap valid? -: "+validMaxHeap(arr, new LinkedList<>(List.of(0))));
    }

    private static void heapify(List<Integer> arr, int i, int n) {
      if(i >= n/2) return;
      int max = i;
      int l=2*i+1, r=2*i+2;
      if(l < n && arr.get(l) > arr.get(max)) {
        max = l;
      }
      if(r < n && arr.get(r) > arr.get(max)) {
        max = r;
      }
      if(max != i) {
        swap(arr, max, i);
        heapify(arr, max, n);
      }
    }

    static boolean validMaxHeap(List<Integer> arr, Queue<Integer> q) {
      for (int p = 0; p < arr.size()/2; p++) {
            int l = 2 * p + 1;
            int r = 2 * p + 2;

            if (l < arr.size() && arr.get(p) < arr.get(l)) {
                return false;
            }

            if (r < arr.size() && arr.get(p) < arr.get(r)) {
                return false;
            }
        }
      return true;
    }

    static void swap(List<Integer> arr, int f, int t) {
      int tmp = arr.get(f);
      arr.set(f, arr.get(t));
      arr.set(t, tmp);
    }

    static void heapsort(List<Integer> arr) {
      buildMaxHeap(arr);
      
      for(int i=0; i<arr.size(); i++) {
        swap(arr, 0, arr.size()-i-1);
        heapify(arr, 0, arr.size()-i-1);
      }
    }
}
