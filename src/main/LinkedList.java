package main;

public class LinkedList {

    // NODE CLASS
    public class Node {
        Node next;
        Object data;

        Node() {
            next = null;
        }
    }

    Node head = null;

    // INSERT NODE METHOD
    public void insertNode(Object data) {
        Node newHead = new Node();

        newHead.data = data;

        // Set the new node as the head
        if (head == null) {
            newHead.next = null;
        } else {
            // Link the new node to the previous head
            newHead.next = head;
        }

        head = newHead;
    }

    // DELETE NODE METHOD
    public void deleteNode() {

        // Check if the linked list is empty
        if (head == null) {
            return;
        }

        // Remove the head if it is the only node
        if (head.next == null) {
            head = null;
            return;
        }

        // Traverse the list to find the last node
        Node tail = null;
        Node temp = head;

        while (temp.next != null) {
            tail = temp;
            temp = temp.next;
        }

        // Disconnect the last node
        tail.next = null;
    }

    // TRAVERSE METHOD
    public void traverse() {
        Node temp = head;

        System.out.print("[");

        // Display each node in the linked list
        while (temp != null) {
            System.out.print(temp.data);

            // Print a comma between nodes
            if (temp.next != null) {
                System.out.print(", ");
            }

            temp = temp.next;
        }

        System.out.print("]");
    }

    // COUNT METHOD
    public int count() {
        Node temp = head;
        int size = 0;

        // Count the number of nodes
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        return size;
    }

    // CONTAINS METHOD
    public boolean contains(Object data) {
        Node temp = head;

        // Search for the given data in the linked list
        while (temp != null) {
            if (temp.data.equals(data)) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }
}
