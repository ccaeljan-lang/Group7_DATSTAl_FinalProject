package main;

public class LinkedList {
    public class Node {
        Node next;
        Object data;

        Node() {
            next = null;
        }
    }

    Node head = null;

    public void insertNode(Object data) {
        Node newHead = new Node();

        newHead.data = data;

        if (head == null) {
            newHead.next = null;
        } else {
            newHead.next = head;
        }

        head = newHead;
    }

    public void deleteNode() {
        if (head == null) {
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node tail = null;
        Node temp = head;

        while (temp.next != null) {
            tail = temp;
            temp = temp.next;
        }

        tail.next = null;
    }

    public void traverse() {
        Node temp = head;

        System.out.print("[");

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(", ");
            }

            temp = temp.next;
        }

        System.out.print("]");
    }

    public int count() {
        Node temp = head;
        int size = 0;

        while (temp != null) {
            size++;
            temp = temp.next;
        }

        return size;
    }

    public boolean contains(Object data) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.equals(data)) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }
}