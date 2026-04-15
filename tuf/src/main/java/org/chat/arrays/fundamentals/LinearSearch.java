package org.chat.arrays.fundamentals;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,3};
        int target = 3;
        System.out.println(search(arr, target));
    }

    public static int search(int[] arr, int target){
        int index = -1;
        if (arr[0] == target) return 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == target){
                index = i;
                break;
            }
        }
        return index;
    }
}
