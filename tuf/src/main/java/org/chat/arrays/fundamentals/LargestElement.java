package org.chat.arrays.fundamentals;

public class LargestElement {
    public static void main(String[] args) {
        int []arr = {3,3,6,1};
        System.out.println(largest(arr));
    }

    public static int largest(int []arr){
        if (arr == null || arr.length == 0){
            throw new ArrayIndexOutOfBoundsException("Array is empty");
        }
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
        }
        return max;
    }
}
