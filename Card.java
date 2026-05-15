import java.util.Objects;

public class Card {
    final private String suit; // Hearts, Diamonds, Clubs, or Spades
    final private String color; // Red, Black
    final private String classification; // Face, Number, Ace
    final private String rank; // Ace, 2-10, Jack, Queen, King
    final private int points; // Num points

    public Card(String color, String suit, String rank, String classification, int points) {
        this.suit = suit;
        this.color = color;
        this.classification = classification;
        this.rank = rank;
        this.points = points;
    }

    /*
    * Copy Constructor
    *
    * @param other      Takes another Card object to copy.
    */
    public Card(Card other) {
        this.suit = other.suit;
        this.rank = other.rank;
        this.points = other.points;
        this.color = other.color;
        this.classification = other.classification;
    }

    public void print() {
        String formatted = String.format("%s %s of %s", color, rank, suit);
        System.out.println(formatted);
    }

    /*
    * Allows 2 cards to be compared easily
    *
    * @param obj        A Card object to compare another Card with.
    * @return boolean   A boolean representing whether the Cards match or not.
    */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Card other = (Card) obj;

        // System.out.println(this.suit + " " + other.suit); // DEBUG
        // System.out.println(this.rank + " " + other.rank); // DEBUG
        return this.suit.equals(other.suit) && this.rank.equals(other.rank);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(suit, rank);
    }

    /*
    * Returns a String containing the Suit (Hearts, Clubs, Spades, Diamonds)
    *
    * @return String containing "Hearts", "Clubs", "Spades", or "Diamonds"
    */
    public String getSuit() {
        return this.suit;
    }

    public String getColor() {
        return this.color;
    }

    public String getClassification() {
        return this.classification;
    }

    public String getRank() {
        return this.rank;
    }

    public int getPoints() {
        return this.points;
    }
}