package org.chat.arrays.matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortMatrix {
    public static void main(String[] args) {
        List<List<Integer>> v
                = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(5, 4, 7)),
                new ArrayList<>(Arrays.asList(1, 3, 8)),
                new ArrayList<>(Arrays.asList(2, 9, 6))));

        System.out.println(Sort(v));
    }

    public static List<List<Integer>> Sort(List<List<Integer>> mat){
        int n = mat.size();
        List<Integer> li = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                li.add(mat.get(i).get(j));
            }
        }
        Collections.sort(li);
        int k = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat.get(i).set(j, li.get(k++));
            }
        }
        return mat;
    }
}
