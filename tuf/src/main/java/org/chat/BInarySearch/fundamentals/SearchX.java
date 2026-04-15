package org.chat.BInarySearch.fundamentals;

public class SearchX {
    public static void main(String[] args) {
        int[] arr = {-1,0,3,5,9,12};
        int target = 9;
        System.out.println(search(arr, target));
    }

    public static int search(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        while (start <= end){
            int mid = (start + end) / 2;
            if (arr[mid] == target){
                return mid;
            } else if (arr[mid] < target){
                start = start + 1;
            } else {
                end = end - 1;
            }
        }
        return -1;
    }
}
