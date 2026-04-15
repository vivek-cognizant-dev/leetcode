package org.chat.BInarySearch.fundamentals;

public class LowerBound {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3};
        int target = 2;

    }

    public static int lb(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        while (start <= end){
            int mid = (start +  end) / 2;
            if (arr[mid] >= target){
                end = mid + 1;
            } else {
                start = mid - 1;
            }
        }
        return -1;
    }
}
