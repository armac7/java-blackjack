import java.util.Random;

public class Deck {
    Card[] deck = new Card[52];

    public Deck() {
        buildDeck();
    }

    public Deck(boolean shuffle) {
        buildDeck();

        if (shuffle)
            shuffleDeck();
    }

    /*
    * Builds the deck with standard 52 cards, not shuffled.
    */
    public void buildDeck() {
        // builds the deck
        String[] suits = { "Hearts", "Diamonds", "Clubs", "Spades" };
        String[] ranks = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };

        int i = 0;
        // for each suit and rank, build the appropriate card and put it in the deck
        for (var suit : suits) {
            for (var rank : ranks) {
                int points;
                String color = "Red";
                String classification = "Number";

                if ("A".equals(rank) || "J".equals(rank) || "Q".equals(rank) || "K".equals(rank)) {
                    points = 10;
                    classification = "Face";
                } else
                    points = Integer.parseInt(rank);

                if ("Clubs".equals(suit) || "Spades".equals(suit))
                    color = "Black";

                // NOTE: this passes cards by reference into the Card[], not by value.
                // deck[i] does not store a Card object, but the memory address pointing to that object.
                // In C++, memory management would be involved. Not sure about here as I'm relearning Java.
                Card cardToInsert = new Card(color, suit, rank, classification, points);
                deck[i] = cardToInsert;
                i++;
            }
        }
    }

    /*
    * Deals a card from the top of the deck, removing the card.
    *
    * @return Either null if there is no deck or a reference to the Card object.
    */
    public Card dealCard() {
        if (deck.length == 0)
            return null;

        Card toDeal = deck[0];
        removeFromFront();
        return toDeal;
    }

    /*
    * Uses a Fisher-Yates shuffle to shuffle the deck.
    */
    public void shuffleDeck() {
        Random rand = new Random();
        for (int i = 0; i < deck.length; i++) {
            int randomSlot = rand.nextInt(deck.length);
            Card temp = deck[randomSlot];
            deck[randomSlot] = deck[i];
            deck[i] = temp;
        }
    }

    /*
    * Checks the deck for a desired card
    * 
    * @param desired        A Card object passed to the method for finding
    * @return               Returns a boolean (true if found, false if not)
    */
    public boolean checkDeckForCard(Card desired) {
        for (var card : deck) {
            // if card matched the desired card (same suit and rank), card found
            if (card.equals(desired)) {
                return true;
            }
        }
        return false;
    }

    public Card getCardAtIndex(int i) {
        return deck[i];
    }

    /*
    * Removes a card from the deck
    *
    * @param toRemove       A Card object passed to be removed (if found)
    * @return boolean       Returns a boolean on if the card is successfully removed or not
    */
    public boolean remove(Card toRemove) {
        // checks to see if the card desired to remove is in the deck
        if (!checkDeckForCard(toRemove))
            return false;

        Card[] newDeck = new Card[deck.length - 1];
        int i = 0;

        // allocates all cards except the one to remove to a new deck
        for (var card : deck) {
            if (card.getSuit().equals(toRemove.getSuit()) && card.getRank().equals(toRemove.getRank()))
                continue;
            newDeck[i] = card;
            i++;
        }
        deck = newDeck;

        return true;
    }

    /*
    * Removes from the front of deck.
    */
    public boolean removeFromFront() {
        if (deck.length == 0)
            return false;

        Card[] newDeck = new Card[deck.length - 1];

        System.arraycopy(deck, 1, newDeck, 0, deck.length - 1);

        deck = newDeck;
        return true;
    }

    /*
    * Removes from the bottom of deck.
    */
    public boolean removeFromBottom() {
        if (deck.length == 0)
            return false;

        Card[] newDeck = new Card[deck.length - 1];

        System.arraycopy(deck, 0, newDeck, 0, deck.length - 1);
        deck = newDeck;

        return true;
    }

    /*
    * Prints the whole deck.
    */
    public void print() {
        System.out.println("Deck (" + deck.length + "): ");
        for (var card : deck) {
            System.out.print("\t");
            card.print();
        }
    }

    /*
    * Returns the current count of cards in the deck.
    */
    public int count() {
        return deck.length;
    }
}
