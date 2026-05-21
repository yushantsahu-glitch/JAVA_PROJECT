import java.util.Scanner;

class Bidder {
    int bidderId;
    String bidderName;

    Bidder(int id, String name) {
        bidderId = id;
        bidderName = name;
    }
}

class Item {
    int itemId;
    String itemName;
    double basePrice;
    double highestBid;
    String highestBidder;
    boolean auctionActive;

    Item(int id, String name, double price) {
        itemId = id;
        itemName = name;
        basePrice = price;
        highestBid = price;
        highestBidder = "None";
        auctionActive = true;
    }

    void placeBid(Bidder bidder, double bidAmount) {
        if (!auctionActive) {
            System.out.println("Auction already ended!");
            return;
        }

        if (bidAmount > highestBid) {
            highestBid = bidAmount;
            highestBidder = bidder.bidderName;
            System.out.println("Bid Accepted for "+bidder.bidderName);
        } else {
            System.out.println("Bid Rejected for "+bidder.bidderName);
        }
    }

    void endAuction() {
        auctionActive = false;
        System.out.println("\nAuction Ended!");
        System.out.println("Winner: " + highestBidder);
        System.out.println("Final Price: ₹" + highestBid);
    }
}

public class AuctionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Item item = new Item(1, "Laptop", 50000);

        System.out.println("Item: " + item.itemName);
        System.out.println("Base Price: ₹" + item.basePrice);

        Bidder b1 = new Bidder(1, "A");
        Bidder b2 = new Bidder(2, "B");
        Bidder b3 = new Bidder(3, "C");

        item.placeBid(b1, 52000);
        item.placeBid(b2, 51000);
        item.placeBid(b3, 55000);

        item.endAuction();
    }
}