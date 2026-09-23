package org.arno.linkedlist;


public class NodeTraversal {

    private static Node head;
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }

    }


    public static void traverseNode(Node head){
        Node current = head;
        while(current != null){
            System.out.print(current.data);
            if(current.next != null){
                System.out.print("->");
            }

            current = current.next;
        }
        System.out.println();
    }

    public static void insertAtBeginning(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;

    }

    public static Node deleteFromBeginning(Node head){
        if(head == null){
            return null;
        }
        Node current = head;
        head = head.next;
        current = null;

        return head;


    }
    public static Node deleteFromEnd(Node head){
        //return null when the list is empty
        if(head == null){
            return null;
        }
        //contains one node
        if (head.next == null){
          return null;
        }

        Node secondLast = head;
        //traverse to the second last node
        while(secondLast.next.next != null){
            secondLast = secondLast.next;
        }
        secondLast.next = null;
        return head;

    }

    public static Node deleteFromAPosition(int position,Node head){
        //Assume the position is valid.
        if(position == 1){
            head = head.next;
        }
        Node previous = head;

        //traverse up to the previous node
        //count variablekeepstrack of the position before
        int count = 1;
        while(count < position - 1){
            previous = previous.next;
            count ++;

        }
        Node current = previous.next;
        previous.next = current.next;
        return head;
    }

    public static void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
        }
        Node current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;

    }

    public static void insertAtPos(int pos, int data){
        int count = 1;
        Node newNode = new Node(data);
        if(pos == 1){
           newNode.next = head;
           head = newNode;
        }
        Node current = head;
        while(null != current){

            if(pos -1 == count){
               newNode.next = current.next;
               current.next = newNode;
            }
            current = current.next;
            count ++;
        }
    }

    static void main() {
        NodeTraversal  ndd = new NodeTraversal();

        ndd.head = new Node(40);
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(15);

        //Linking the nodes to form a chain
        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = null;

        traverseNode(head);
        insertAtBeginning(21);
        System.out.println();
        traverseNode(head);

        insertAtBeginning(34);
        insertAtBeginning(35);
        insertAtBeginning(44);
        insertAtBeginning(54);
        insertAtBeginning(74);

        insertAtEnd(88);

        traverseNode(head);

        insertAtPos(3,84);

        traverseNode(head);
        insertAtPos(13,45);
        traverseNode(head);

        insertAtPos(1,123);
        traverseNode(head);

        head = deleteFromBeginning(head);
        traverseNode(head);

        head = deleteFromEnd(head);
        traverseNode(head);



    }
}
