package main;

import java.util.Objects;

public class LinkedList<T> {

    // NODE CLASS (static to avoid holding an implicit reference to the outer list)
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head = null;
    private int size = 0;

    // INSERT NODE AT THE FRONT (O(1))
    public void insertNode(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // APPEND NODE TO THE END (O(n))
    public void appendNode(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
    }

    // DELETE NODE FROM THE HEAD (O(1)) — returns the removed data, or null if empty
    public T deleteNode() {
        if (head == null) {
            return null;
        }

        T removedData = head.data;
        head = head.next;
        size--;
        return removedData;
    }

    // CHECK IF THE LIST IS EMPTY
    public boolean isEmpty() {
        return head == null;
    }

    // PEEK AT THE HEAD DATA WITHOUT REMOVING IT
    public T peek() {
        return head == null ? null : head.data;
    }

    // TRAVERSE METHOD — prints the list contents
    public void traverse() {
        Node<T> temp = head;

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

    // COUNT / SIZE METHOD
    public int count() {
        return size;
    }

    // CONTAINS METHOD — null-safe (won't throw NullPointerException)
    public boolean contains(T data) {
        Node<T> temp = head;

        while (temp != null) {
            if (Objects.equals(temp.data, data)) {
                return true;
            }
            temp = temp.next;
        }

        return false;
    }

    // GET NODE AT INDEX (O(n))
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node<T> temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp.data;
    }
}
