package Tree;

import java.util.Scanner;

public class BinaryTree {
    private static class Node{
        int value;
        Node left;
        Node right;
    public Node(int value){
        this.value=value;
        }
    }
    private Node root;

    // insert elements
    public void populate(Scanner sc){
        System.out.print("Enter the root Node: ");
        int value =sc.nextInt();
        root = new Node(value);
        populate(sc,root);
    }
    private void populate(Scanner sc ,Node node){
        System.out.println("Do u want to enter the left of" + node.value);
        boolean left = sc.nextBoolean();
        if(left){
            System.out.println("enter the value of the left of " + node.value);
            int value = sc.nextInt();
            node.left = new Node(value);
            populate(sc,node.left);
        }
    }
}
