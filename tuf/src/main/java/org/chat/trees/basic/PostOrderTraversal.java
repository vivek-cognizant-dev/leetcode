package org.chat.trees.basic;

import java.util.ArrayList;
import java.util.List;

public class PostOrderTraversal {
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        List<Integer> list = postOrder(root);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
    }

    public static List<Integer> postOrder(Node root){
        List<Integer> list = new ArrayList<>();
        recursivePostOrder(root, list);
        return list;
    }

    public static void recursivePostOrder(Node root, List<Integer> list){
        if (root != null){
            recursivePostOrder(root.left,list);
            recursivePostOrder(root.right, list);
            list.add(root.data);
        }
    }
}
