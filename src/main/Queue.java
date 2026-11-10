package main;

public class Queue {

    Node front;
    Node rear;

    // NODE CLASS
    public class Node {
        Node next;
        Object data;

        Node() {
            next = null;
        }
    }

    // ENQUEUE METHOD
    public void enqueue(Object data) {
        Node newNode = new Node();

        newNode.data = data;

        // Set both pointers if the queue is empty
        if (front == null) {
            front = rear = newNode;
        } else {
            // Link the new node after the rear
            rear.next = newNode;
            rear = newNode;
        }
    }

    // DEQUEUE METHOD
    public Object dequeue() {
        // Check if the queue is empty
        if (isEmpty()) {
            return null;
        }

        // Store the front node and move front to the next node
        Node temp = front;
        front = front.next;

        // Reset rear if the queue becomes empty
        if (isEmpty()) {
            rear = null;
        }

        // Disconnect the removed node
        temp.next = null;

        return temp.data;
    }

    // IS EMPTY METHOD
    public boolean isEmpty() {
        return front == null;
    }
}