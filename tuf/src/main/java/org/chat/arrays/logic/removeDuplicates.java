package org.chat.arrays.logic;

import java.util.HashSet;
import java.util.Set;

public class removeDuplicates {
    public static void main(String[] args) {
        int[] arr = {-2, 2, 4, 4, 4, 4, 5, 5};
        System.out.println(removeDup(arr));
    }

    public static int removeDup(int[] arr){
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != arr[j]){
                j++;
                arr[j] = arr[i];
            }
        }
        return j+1;
    }
}
