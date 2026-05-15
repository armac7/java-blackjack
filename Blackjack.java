public class Blackjack {
    final int MAX_HAND = 5;
    Hand dealer = new Hand(MAX_HAND);
    Hand player = new Hand(MAX_HAND);
    Deck deck = new Deck(true);
    boolean win = false;
    boolean playing = true;

    public Blackjack() {
        // Deals cards out.
        // NOTE: Need to make it where Dealer gets a second, obfuscated card that only shows after the first turn or if player stands.
        player.addToHand(deck.dealCard());
        dealer.addToHand(deck.dealCard());
        player.addToHand(deck.dealCard());
        dealer.addToHand(deck.dealCard());


    }

    public void printBoard() {
        System.out.println("Dealer: ");
        dealer.print();
        System.out.println("SUM: " + dealer.getSum());

        System.out.println();

        System.out.println("Player: ");
        player.print();
        System.out.println("SUM: " + player.getSum());
    }
    
}