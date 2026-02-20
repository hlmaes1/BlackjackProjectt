//Filename: Card.java
//Description: Defines a playing card with a suit and rank, including comparison logic for sorting.
//Author: Hector L. Maes
//Date Last Modified: 05/09/2025

import java.util.Random;

public class Card implements Comparable<Card> { 
    private String suit;
    private String rank;
    
    private static final String[] SUITS = {"Clubs", "Diamonds", "Hearts", "Spades"};
    private static final String[] RANK_ORDER = {
        "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", 
        "Nine", "Ten", "Jack", "Queen", "King", "Ace"}; 

    //updated Card constructor
    public Card(String suit, String rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public Card() {
        Random rand = new Random();
        this.suit = SUITS[rand.nextInt(SUITS.length)];
        this.rank = RANK_ORDER[rand.nextInt(RANK_ORDER.length)];
    }

    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }

    public String toString() {
        return rank + " of " + suit;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card card = (Card) obj;
        return rank.equals(card.rank) && suit.equals(card.suit);
    }

    public int compareTo(Card other) {
        int thisRankIndex = getRankIndex(this.rank);
        int otherRankIndex = getRankIndex(other.rank);   
        if (thisRankIndex != otherRankIndex) {
            return Integer.compare(thisRankIndex, otherRankIndex);
        } else {
            return this.suit.compareTo(other.suit);
        }
    }
    
    private int getRankIndex(String rank) {
        for (int i = 0; i < RANK_ORDER.length; i++) {
            if (RANK_ORDER[i].equals(rank)) {
                return i;
            }            
        }
        return -1;
    }

    //new constructor using int indices
    public Card(int rankIndex, int suitIndex) {
        if (rankIndex < 1 || rankIndex > 13) {
            throw new IllegalArgumentException();
        }
        if (suitIndex < 0 || suitIndex > 3) {
            throw new IllegalArgumentException();
        }
        this.rank = RANK_ORDER[rankIndex - 1]; //shift to 0-based
        this.suit = SUITS[suitIndex];
    }    

    //helper method for blackjack
    public int getBlackjackValue() {
        if (rank.equals("Ace")) return 11; //
        if (rank.equals("Jack") || rank.equals("Queen") || rank.equals("King")) return 10;
        return getRankIndex(rank) + 2;
    }
}