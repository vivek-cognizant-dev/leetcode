package org.chat.arrays.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RearrangeArray {
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, -1, -3, -4};
        System.out.println(Arrays.toString(rearrangeArray2(arr)));
    }


    //optimal approach
    public static int[] rearrangeArray2(int[] arr){
        int n = arr.length;
        int[] ans = new int[arr.length];
        int pos = 0;
        int neg = 1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0){
                ans[neg] = arr[i];
                neg+=2;
            } else {
                ans[pos] = arr[i];
                pos+=2;
            }
        }
        return ans;
    }


    //brute force method
    public static int[] rearrangeArray(int[] arr){
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();
        for (int j : arr) {
            if (j > 0) {
                pos.add(j);
            } else {
                neg.add(j);
            }
        }
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length/2; i++) {
            result[2*i] = pos.get(i);
            result[2*i+1] = neg.get(i);
        }
        return result;
    }
}
