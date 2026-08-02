import java.util.ArrayList;
import java.util.Scanner;

class AuctionItem {
    int id;
    String name;
    double basePrice;
    double highestBid;
    String highestBidder;
    boolean closed;

    AuctionItem(int id, String name, double basePrice) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.highestBid = basePrice;
        this.highestBidder = "No Bids Yet";
        this.closed = false;
    }
}

public class AuctionManagementSystem {

    static ArrayList<AuctionItem> items = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Item
    static void addItem() {

        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (AuctionItem item : items) {
            if (item.id == id) {
                System.out.println("Item ID already exists!");
                return;
            }
        }

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Price: ");
        double price = sc.nextDouble();

        items.add(new AuctionItem(id, name, price));

        System.out.println("Item Added Successfully!");
    }

    // View Items
    static void viewItems() {

        if (items.isEmpty()) {
            System.out.println("No Items Available.");
            return;
        }

        System.out.println("\n------------------------------------------------------------");
        System.out.printf("%-5s %-15s %-12s %-12s %-10s\n",
                "ID", "Item", "Base", "Highest", "Status");
        System.out.println("------------------------------------------------------------");

        for (AuctionItem item : items) {
            String status = item.closed ? "Closed" : "Open";

            System.out.printf("%-5d %-15s %-12.2f %-12.2f %-10s\n",
                    item.id,
                    item.name,
                    item.basePrice,
                    item.highestBid,
                    status);
        }
    }

    // Place Bid
    static void placeBid() {

        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (AuctionItem item : items) {

            if (item.id == id) {

                if (item.closed) {
                    System.out.println("Auction already closed.");
                    return;
                }

                System.out.print("Enter Bidder Name: ");
                String bidder = sc.nextLine();

                System.out.print("Enter Bid Amount: ");
                double bid = sc.nextDouble();

                if (bid > item.highestBid) {

                    item.highestBid = bid;
                    item.highestBidder = bidder;

                    System.out.println("Bid Accepted!");

                } else {

                    System.out.println("Bid should be greater than current highest bid.");

                }

                return;
            }
        }

        System.out.println("Item Not Found.");
    }

    // Close Auction
    static void closeAuction() {

        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();

        for (AuctionItem item : items) {

            if (item.id == id) {

                if (item.closed) {
                    System.out.println("Auction already closed.");
                    return;
                }

                item.closed = true;

                System.out.println("\nAuction Closed Successfully!");

                if (item.highestBidder.equals("No Bids Yet")) {

                    System.out.println("No bids were placed.");

                } else {

                    System.out.println("Winner : " + item.highestBidder);
                    System.out.println("Winning Bid : " + item.highestBid);

                }

                return;
            }
        }

        System.out.println("Item Not Found.");
    }

    // Show Sold Items
    static void showSoldItems() {

        boolean found = false;

        System.out.println("\n========== SOLD ITEMS ==========");

        for (AuctionItem item : items) {

            if (item.closed) {

                found = true;

                System.out.println("----------------------------");
                System.out.println("Item ID : " + item.id);
                System.out.println("Item Name : " + item.name);
                System.out.println("Winner : " + item.highestBidder);
                System.out.println("Winning Bid : " + item.highestBid);

            }

        }

        if (!found) {
            System.out.println("No Sold Items.");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== AUCTION MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Place Bid");
            System.out.println("4. Close Auction");
            System.out.println("5. Show Sold Items");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    viewItems();
                    break;

                case 3:
                    placeBid();
                    break;

                case 4:
                    closeAuction();
                    break;

                case 5:
                    showSoldItems();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while (choice != 6);

        sc.close();
    }
}
