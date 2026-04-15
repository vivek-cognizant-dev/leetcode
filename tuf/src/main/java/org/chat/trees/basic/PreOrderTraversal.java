package org.chat.trees.basic;

import java.util.ArrayList;
import java.util.List;

public class PreOrderTraversal {
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        List<Integer> list = preOrder(root);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
    }

    public static List<Integer> preOrder(Node root){
        List<Integer> li = new ArrayList<>();
        recursivePreOrder(root, li);
        return li;
    }

    public static void recursivePreOrder(Node root, List<Integer> list){
        if (root != null){
            list.add(root.data);
            recursivePreOrder(root.left,list);
            recursivePreOrder(root.right, list);
        }
    }
}
