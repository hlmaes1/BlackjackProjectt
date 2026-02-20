//Filename: DeckOfCards.java
//Description: Manages a stack-based deck of playing cards with operations to fill, shuffle, draw, and display cards.
//Author: Hector L. Maes
//Date Last Modified: 05/09/2025

import java.util.Random;

public class DeckOfCards {
    private LinkedStack<Card> deck;
    private int numCards;

    public DeckOfCards() {
        deck = new LinkedStack<>();
        numCards = 0;
    }

    public void fillDeck() {
        if (!deck.isEmpty()) {
            throw new RuntimeException();
        }
        for (int suit = 0; suit < 4; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                deck.push(new Card(rank, suit));
                numCards++;
            }
        }
    }

    public void shuffleDeck() {
        if (deck.isEmpty()) {
            throw new RuntimeException();
        }
        Random rand = new Random();
        for (int i = 0; i < numCards; i++) {
            int j = rand.nextInt(numCards); //random index 0 to numcards
            deck.swap(i, j);
        }
    }

    //draw card from deck(removes top card)
    public Card drawCard() {
        if (deck.isEmpty()) {
            throw new RuntimeException();
        }
        numCards--;
        return deck.pop();
    }

    public void putCardOnTop(Card card) {
        deck.push(card);
        numCards++;
    }

    //build a full deck of cards
    public void buildDeck() {
        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
        String[] ranks = {"Two", "Three", "Four", "Five", "Six", "Seven", "Eight",
                          "Nine", "Ten", "Jack", "Queen", "King", "Ace"};
        for (String suit : suits) {
            for (String rank : ranks) {
                deck.push(new Card(rank, suit));
                numCards++;
            }
        }
    }

    //check how many cards left in deck
    public int cardsLeft() {
        return numCards;
    }

    //displays deck as string
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(Number of cards left: ").append(numCards).append(") Here's a peek at the deck: ");
        ListNode<Card> current = deck.getTop();
        int count = 1;
        while (current != null) {
            sb.append(count).append(": ").append(current.getItem().toString());
            if (current.getNext() != null) {
                sb.append(" ");
            }
            current = current.getNext();
            count++;
        }
        return sb.toString();
    }
}