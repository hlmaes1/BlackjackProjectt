//Filename: LinkedStack.java
//Description: Implements a generic stack using a linked list, providing push, pop, peek, and swap operations.
//Author: Hector L. Maes
//Date Last Modified: 05/09/2025

public class LinkedStack<E> implements Stack<E> {
    private ListNode<E> top;

    public LinkedStack() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public E peek() {
        if (isEmpty()) {
            throw new RuntimeException();
        }
        return top.getItem();
    }

    public E pop() {
        if (isEmpty()) {
            throw new RuntimeException();
        }
        E result = top.getItem();
        top = top.getNext();
        return result;
    }

    public void push(E target) {
        top = new ListNode<E>(target, top);
    }

    public void swap(int index1, int index2) {
        if (index1 == index2) return;
    
        ListNode<E> node1 = null;
        ListNode<E> node2 = null;
        ListNode<E> current = top;
        int currentIndex = 0;

        while (current != null) {
            if (currentIndex == index1) {
                node1 = current;
            }
            if (currentIndex == index2) {
                node2 = current;
            }
            current = current.getNext();
            currentIndex++;
        }

        E temp = node1.getItem();
        node1.setItem(node2.getItem());
        node2.setItem(temp);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode<E> current = top;
        while (current != null) {
            sb.append(current.toString());
            sb.append("\n"); //line break between items
            current = current.getNext(); 
        }
        return sb.toString();
    }

    public ListNode<E> getTop() {
        return top;
    }
}