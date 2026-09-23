package org.arno.linkedlist;

public class Node {

    //This program demonstrates structure of a node.It shows how a node looks like,with
    //two parts, data and reference to the next node.

    //data of the current node
    int data;
    //reference to the next node
    Node next;

    //constructor
    public Node(int data){
        this.data = data;
        this.next = null;
    }

    static void main() {
        Node head = new Node(40);
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(15);

        //Linking the nodes to form a chain
        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = null;

        //output node contents
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("null");



    }

}
