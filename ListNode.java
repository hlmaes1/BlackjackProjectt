//Filename: ListNode.java
//Description: Represents a single node in a linked list, holding a data item and reference to the next node.
//Author: Hector L. Maes
//Date Last Modified: 05/09/2025

public class ListNode<E> {
    private E item;
    private ListNode<E> next;

    public ListNode(E item) {
        this(item, null);
    }

    public ListNode(E item, ListNode<E> next) {
        this.item = item;
        this.next = next;
    }

    public E getItem() {
        return item;
    }

    public ListNode<E> getNext() {
        return next;
    }

    public void setItem(E item) {
        this.item = item;
    }

    public void setNext(ListNode<E> next) {
        this.next = next;
    }

    public String toString() {
        if (item != null) {
            return ((item).toString()); //parentheses(cast + call toString)
        } else {
            return "null";
        }    
    }
}