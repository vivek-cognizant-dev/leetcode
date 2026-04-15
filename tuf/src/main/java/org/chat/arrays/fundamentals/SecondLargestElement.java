package org.chat.arrays.fundamentals;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {10, 10, 10, 10};
        System.out.println(secondLar2(arr));
    }

    //two loops
    public static int secondLar(int[] arr){
        int largest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (largest < arr[i]){
                largest = arr[i];
            }
        }

        int sLar = arr[0];
        for (int i = 0; i < arr.length ;  i++) {
            if (arr[i] > sLar && arr[i] != largest){
                sLar = arr[i];
            }
        }
        return sLar;
    }

    //single loop
    public static int secondLar2(int[] arr){
        if (arr == null || arr.length < 2){
            return -1;
        }
        int largest = Integer.MIN_VALUE;
        int sLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest){
                sLargest = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > sLargest){
                sLargest = arr[i];
            }
        }

        if (sLargest == Integer.MIN_VALUE){
            return -1;
        }
        return sLargest;
    }
}
