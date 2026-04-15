package org.chat.arrays.logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class UnionOfArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 2, 7};
        System.out.println(Arrays.toString(union2(arr1,arr2)));
    }

    public static int[] union2(int[] arr1, int[] arr2){
        int i = 0;
        int j = 0;
        ArrayList<Integer> li = new ArrayList<>();
        while (i < arr1.length && j < arr2.length){
            if (i > 0 && arr1[i] == arr1[i-1]){
                i++;
                continue;
            }
            if (j > 0 && arr2[j] == arr2[j-1]){
                j++;
                continue;
            }

            if (arr1[i] < arr2[j]){
                li.add(arr1[i]);
                i++;
            } else if (arr2[j] < arr1[i]){
                li.add(arr2[j]);
                j++;
            } else {
                li.add(arr1[i]);
                i++;
                j++;
            }
        }

        while (i < arr1.length){
            if (i > 0 && arr1[i] == arr1[i-1]){
                i++;
                continue;
            }
            li.add(arr1[i]);
            i++;
        }

        while (j < arr2.length){
            if (j > 0 && arr1[j] == arr1[j-1]){
                j++;
                continue;
            }
            li.add(arr1[j]);
            j++;
        }
        int[] temp = new int[li.size()];
        int k = 0;
        for (int x : li){
            temp[k++] = x;
        }
        return temp;
    }

    public static int[] union(int[] arr1, int[] arr2){
        if (arr1.length == 0){
            return arr2;
        }
        if (arr2.length == 0){
            return arr1;
        }

        HashSet<Integer> st = new HashSet<>();
        for (int i = 0; i < arr1.length; i++) {
            st.add(arr1[i]);
        }
        for (int i = 0; i < arr2.length; i++) {
            st.add(arr2[i]);
        }
        int[] uni = new int[st.size()];
        int index = 0;
       for (int num : st){
           uni[index++] = num;
       }
       return uni;
    }
}
