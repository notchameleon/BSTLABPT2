package com.mycompany.csc229_bst_example;
/**
 *
 * @author MoaathAlrajab
 */
import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    private BstNode root;

    public boolean isEmpty() {
        return (this.root == null);
    }

    public void insert(Integer data) {

        System.out.print("[input: " + data + "]");
        if (root == null) {
            this.root = new BstNode(data);
            System.out.println(" -> inserted: " + data);
            return;
        }
        insertNode(this.root, data);
        System.out.print(" -> inserted: " + data);
        System.out.println();
    }

    private BstNode insertNode(BstNode root, Integer data) {

        BstNode tmpNode = null;
        System.out.print(" ->" + root.getData());
        if (root.getData() >= data) {
            System.out.print(" [L]");
            if (root.getLeft() == null) {
                root.setLeft(new BstNode(data));
                return root.getLeft();
            } else {
                tmpNode = root.getLeft();
            }
        } else {
            System.out.print(" [R]");
            if (root.getRight() == null) {
                root.setRight(new BstNode(data));
                return root.getRight();
            } else {
                tmpNode = root.getRight();
            }
        }
        return insertNode(tmpNode, data);
    }

    public void inOrderTraversal() {
        doInOrder(this.root);
    }

    private void doInOrder(BstNode root) {

        // ToDo 1: complete InOrder Traversal
        if (root != null)
        {
            doInOrder(root.getLeft());
            System.out.println(root.getData());
            doInOrder(root.getRight());
        }





    }
        public void preOrderTraversal() {
        // ToDo 2: complete the pre-order travesal .
        doPreOrder(this.root);
    }

    private void doPreOrder(BstNode root)
    {
        if (root != null) {
            System.out.println(root.getData());
            doPreOrder(root.getLeft());
            doPreOrder(root.getRight());
        }

    }



    public Integer findHeight() {

        // ToDo 3: Find the height of a tree

        return height(this.root);
    }

    private int height(BstNode root)
    {
        if (root == null)
        {
            return -1;
        }

        return 1 + Math.max(height(root.getLeft()), height(root.getRight()));
    }

    public int getDepth(BstNode node) {
        //ToDo 4: complete getDepth of a node
        if (node == null) return -1;
        BstNode current = this.root;
        int depth = 0;

        while (current != null)
        {
            if (node.getData().equals(current.getData()))
            {
                return depth;
            }

            current = (node.getData() < current.getData()) ? current.getLeft() : current.getRight();
            depth++;
        }

        return -1;


    }


    public void print()
    {
        System.out.println("\n==== BST Print ===== \n");
        print("", root, false);   // <-- this calls a 3-parameter print
    }


   private void print(String prefix, BstNode node, boolean isleft) {
       if(node == null) return;
       print(prefix + "    ", node.getRight(), false);
       System.out.println(prefix + node.getData());
       print(prefix + "    ", node.getLeft(), true);
   }


}
