package org.chat.arrays.logic;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 4, 5, 6};
        System.out.println(missingNumber(arr));
    }

    public static int missingNumber(int[] arr){
        int N = arr.length;
        int sum = (N * (N + 1)) / 2;
        int sum2 = 0;
        for (int i = 0; i < arr.length; i++) {
            sum2 += arr[i];
        }
        return sum - sum2;
    }
}
