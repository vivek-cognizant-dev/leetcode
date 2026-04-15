package org.chat.arrays.fundamentals;

import java.io.BufferedReader;
import java.util.Arrays;
import java.util.Scanner;

public class LeftRotateByKPlaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        leftRotateByK(arr,k);
        System.out.println(Arrays.toString(arr));

        sc.close();
    }

    public static void leftRotateByK(int[] arr, int k){
            k = k % arr.length;
            rotate(arr,0,k-1);
            rotate(arr, k,arr.length-1);
            rotate(arr,0,arr.length-1);
    }

    public static void rotate(int[] arr, int start, int end){
        while (start <= end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
