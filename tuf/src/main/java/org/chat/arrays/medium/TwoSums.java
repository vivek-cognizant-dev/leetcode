package org.chat.arrays.medium;

import java.net.Inet4Address;
import java.util.*;

public class TwoSums {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, -7, 6, -3};
        int target = 0;
        System.out.println(Arrays.toString(TwoSum(arr,target)));
    }

    //brute force method
    public static int[] TwoSum(int[] arr, int target){
        if (arr == null || arr.length == 0){
            return null;
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target){
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {-1,-1};
    }

    //better approach
    public static int[] TwoSum2(int[] arr, int target){
        if (arr == null || arr.length == 0){
            return null;
        }

        Map<Integer, Integer> st = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int temp = target - arr[i];
            if (st.containsKey(temp)){
                return new int[] {i, st.get(temp)};
            } else {
                st.put(arr[i], i);
            }
        }
        return new int[] {-1,-1};
    }

    //optimal approach
    public static int[] TwoSum3(int[] arr, int target){
        if (arr == null || arr.length == 0){
            return null;
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int temp = target - arr[i];
            if (map.containsKey(temp)){
                return new int[] {i, map.get(temp)};
            } else {
                map.put(arr[i], i);
            }
        }
        return new int[] {-1,-1};
    }
}
