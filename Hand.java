public class Hand {
    final int allowedHandSize;
    int inHand;
    Card[] hand;

    public Hand(int allowedHandSize) {
        this.allowedHandSize = allowedHandSize;
        hand = new Card[allowedHandSize];
        inHand = 0;
    }

    public boolean handFull() {
        return inHand == allowedHandSize;
    }

    public int getSum() {
        int sum = 0;
        for (var card : hand) {
            if (card == null)
                continue;

            sum += card.getPoints();
        }

        return sum;
    }

    public boolean addToHand(Card toAdd) {
        if (handFull())
            return false;

        for (int i = 0; i < hand.length; i++) {
            if (hand[i] == null) {
                hand[i] = toAdd;
                inHand++;
                return true;
            }
        }
        
        return true;
    }

    public void print() {
        if (hand.length <= 0)
            System.out.println("Hand is empty.");

        for (var card : this.hand) {
            if (card == null)
                continue;
            
            card.print();
        }
    }
}
