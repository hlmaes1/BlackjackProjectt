//Filename: PlayAGame.java
//Description: Main class that simulates drawing cards from a deck, interacting with the user via console input.
//Author: Hector L. Maes
//Date Last Modified: 05/09/2025

import java.util.Scanner;

public class PlayAGame {
    //NOTE: this program first follows the guidelines of HW19
    //and then proceeds to play a simplified Blackjack game after.
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //create main deck and discard pile
        DeckOfCards myDeck = new DeckOfCards();
        DeckOfCards discardPile = new DeckOfCards();

        System.out.println("-Shall we play a game?");
        myDeck.fillDeck();
        myDeck.shuffleDeck();

        System.out.print("-How many cards would you like? ");
        int numCards = in.nextInt();
        Card[] playerHand = new Card[numCards];
        System.out.println();

        System.out.println("-Drawing " + numCards + " cards.");
        System.out.println("-My hand:");
        for (int i = 0; i < numCards; i++) {
            playerHand[i] = myDeck.drawCard();
            System.out.println(playerHand[i]);
        }
        System.out.println();

        System.out.println("-Looking at the deck:");
        System.out.println(myDeck);
        System.out.println();

        System.out.println("-Returning the cards to the discard pile.");
        for (Card card : playerHand) {
            discardPile.putCardOnTop(card);
        }

        System.out.println("-Discard pile:");
        System.out.println(discardPile);

        //begin blackjack bonus
        System.out.println("---------------------------------------------------------------");
        System.out.println();

        System.out.print("-Shall we play a DIFFERENT game? (y/n): ");
        String playBlackjack = in.next().toLowerCase();

        if (playBlackjack.equals("y")) {
            boolean playAgain = true;

            while (playAgain) {
                //reset deck for blackjack game
                myDeck = new DeckOfCards();
                myDeck.fillDeck();
                myDeck.shuffleDeck();

                //create hands for both player and dealer
                LinkedStack<Card> playerBlackjackHand = new LinkedStack<>();
                LinkedStack<Card> dealerBlackjackHand = new LinkedStack<>();

                //deal initial 2 cards to each
                Card playerCard1 = myDeck.drawCard();
                Card playerCard2 = myDeck.drawCard();
                playerBlackjackHand.push(playerCard1);
                playerBlackjackHand.push(playerCard2);

                Card dealerCard1 = myDeck.drawCard();
                Card dealerCard2 = myDeck.drawCard();
                dealerBlackjackHand.push(dealerCard1);
                dealerBlackjackHand.push(dealerCard2);

                //show hands
                System.out.println();
                System.out.println("--- WELCOME TO BLACKJACK ---");
                System.out.println("Let's Begin:");
                System.out.println();
                System.out.println("Dealer's Hand: " + dealerCard1 + " and [facedown card]");
                System.out.println();
                System.out.println("Your Hand: " + playerCard1 + " and " + playerCard2);

                boolean playerBusted = false;

                //player's turn
                while (!playerBusted) {
                    int handValue = getHandValue(playerBlackjackHand);
                    System.out.println("Your hand's value: " + handValue);
                    System.out.println();

                    if (handValue > 21) {
                        System.out.println("LOSER! You busted.");
                        playerBusted = true;
                        break;
                    }

                    System.out.print("Do you want to (H)it or (S)tand? ");
                    String choice = in.next().toLowerCase();
                    System.out.println(); 
                    if (choice.equals("h")) {
                        //player hits
                        Card newCard = myDeck.drawCard();
                        playerBlackjackHand.push(newCard);
                        System.out.println("You drew: " + newCard);
                    } else if (choice.equals("s")) {
                        //player stands
                        break;
                    } else {
                        System.out.println("Invalid input, please type 'H' to hit or 'S' to stand.");
                    }
                }

                //dealer's turn (after player stands or if player hasn't busted)
                if (!playerBusted) {
                    System.out.println();
                    System.out.println("Dealer's turn...");
                    int dealerHandValue = getHandValue(dealerBlackjackHand);

                    //reveal dealer's full hand
                    System.out.println();
                    System.out.println("Dealer's full hand: ");
                    LinkedStack<Card> tempStack = new LinkedStack<>();
                    while (!dealerBlackjackHand.isEmpty()) {
                        Card card = dealerBlackjackHand.pop();
                        System.out.println(card);
                        tempStack.push(card); // save to restore later
                    }
                    //restore dealer stack
                    while (!tempStack.isEmpty()) {
                        dealerBlackjackHand.push(tempStack.pop());
                    }
                    
                    System.out.println();
                    System.out.println("Dealer's hand value: " + dealerHandValue);

                    while (dealerHandValue < 17) {
                        //dealer hits if hand value < 17
                        Card newCard = myDeck.drawCard();
                        dealerBlackjackHand.push(newCard);
                        dealerHandValue = getHandValue(dealerBlackjackHand);
                        System.out.println();
                        System.out.println("Dealer draws: " + newCard);
                    }
                }

                //final game results
                if (!playerBusted) {
                    int playerHandValue = getHandValue(playerBlackjackHand);
                    int dealerHandValue = getHandValue(dealerBlackjackHand);

                    System.out.println();
                    System.out.println("Your final hand's value: " + playerHandValue);
                    System.out.println();
                    System.out.println("Dealer's final hand's value: " + dealerHandValue);

                    if (dealerHandValue > 21 || playerHandValue > dealerHandValue) {
                        System.out.println();
                        System.out.println("Congratulations, you win!");
                    } else if (playerHandValue < dealerHandValue) {
                        System.out.println();
                        System.out.println("Sorry, you lose.");
                    } else {
                        System.out.println();
                        System.out.println("It's a tie!");
                    }
                }
                
                System.out.println();
                System.out.print("Feeling lucky? Play again? (y/n): ");
                String replayChoice = in.next().toLowerCase();
                if (!replayChoice.equals("y")) {
                    playAgain = false;
                }
            }
        }

        in.close();
    }

    //helper method to calculate the hand value for BlackJack
    public static int getHandValue(LinkedStack<Card> hand) {
        int totalValue = 0;
        int aceCount = 0;

        //calculate total hand value and count aces
        LinkedStack<Card> tempStack = new LinkedStack<>();
        while (!hand.isEmpty()) {
            Card card = hand.pop();
            totalValue += card.getBlackjackValue();
            if (card.getRank().equals("Ace")) {
                aceCount++;
            }
            tempStack.push(card);
        }
        //restore the stack
        while (!tempStack.isEmpty()) {
            hand.push(tempStack.pop());
        }

        //adjust for aces (count as 1 if total is over 21)
        while (totalValue > 21 && aceCount > 0) {
            totalValue -= 10; // onverts ace from 11 to 1
            aceCount--;
        }

        return totalValue;
    }
}