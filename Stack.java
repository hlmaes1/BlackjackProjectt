//Filename: Stack.java
//Description: Interface defining the basic stack operations: push, pop, peek, and isEmpty.
//Author: Hector L. Maes
//Date Last Modified: 05/09/2025

// Introduced in Chapter 4
// A last-in, first-out stack.
public interface Stack<E> {

    // Return true if this Stack is empty.
    public boolean isEmpty();
    
    // Return the top item on this Stack, but do not modify the Stack.
    // @throws RuntimeException if this Stack is empty.
    public E peek();
    
    // Remove and return the top item on this Stack.
    // @throws RuntimeException if this Stack is empty.
    public E pop();
    
    // Add target to the top of this Stack.
    public void push(E target);
    }