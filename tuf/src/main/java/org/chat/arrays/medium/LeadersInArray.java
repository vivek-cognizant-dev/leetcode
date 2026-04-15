package org.chat.arrays.medium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {
    public static void main(String[] args) {
        int[] arr = {-3, 4, 5, 1, -4, -5};
        System.out.println(Leaders1(arr));
    }

    //brute force solution
    public static List<Integer> Leaders1(int[] arr){
        List<Integer> li = new ArrayList<>();
        if (arr == null || arr.length == 0){
            return null;
        }
        li.add(arr[arr.length-1]);
        int max = arr[arr.length-1];
        for (int i = arr.length-1; i >= 0; i--) {
            if (arr[i] > max){
                li.add(arr[i]);
                max = arr[i];
            }
        }
        Collections.reverse(li);
        return li;
    }
}
