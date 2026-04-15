package org.chat.trees.basic;

import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InOrderTraversal {
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        List<Integer> li = inOrder(root);
        for (int i = 0; i < li.size(); i++) {
            System.out.print(li.get(i) + " ");
        }
    }

    public static List<Integer> inOrder(Node root){
        List<Integer> list = new ArrayList<>();
        recursiveInOrder(root, list);
        return list;
    }

    public static void recursiveInOrder(Node root, List<Integer> list){
        if (root != null){
            recursiveInOrder(root.left, list);
            list.add(root.data);
            recursiveInOrder(root.right, list);
        }
    }
}
