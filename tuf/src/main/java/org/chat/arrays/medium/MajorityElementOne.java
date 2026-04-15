package org.chat.arrays.medium;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MajorityElementOne {
    public static void main(String[] args) {
        int[] arr = {7, 0, 0, 1, 7, 7, 2, 7, 7};
        System.out.println(MajorityElement2(arr));
    }

    //brute force solution
    public static int MajorityElement(int[] arr){
        for (int i = 0; i < arr.length-1; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]){
                    count++;
                }
            }
            if (count > arr.length / 2){
                return arr[i];
            }
        }
        return -1;
    }

    //better solution
    public static int MajorityElement2(int[] arr){

        if (arr == null || arr.length == 0){
            return -1;
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()){
            if (entry.getValue() > arr.length / 2){
                return entry.getKey();
            }
        }
        return -1;
    }

    //optimal solution
    public static int MajorityElement3(int[] arr){
        int count = 0;
        int temp = 0;
        for (int i = 0; i < arr.length; i++) {
            if (count == 0){
                count = 1;
                temp = arr[i];
            } else if (temp == arr[i]){
                count++;
            } else {
                count--;
            }
        }
        int count1 = 0;
        for (int i = 0; i < arr.length; i++) {
            if (temp == arr[i]);
            count1++;
        }
        if (count1 > arr.length/2){
            return temp;
        }
        return -1;
    }
}
