# Auction Management System

A simple, console-based Java application for managing auctions. This project allows you to list items for auction, place bids, close auctions, and view sold items. It's built entirely using core Java and doesn't rely on external databases or complex architectures.

## Features
- **Add Items**: List new items for auction with a base price.
- **View Items**: Display all available items and their current highest bids.
- **Place Bids**: Users can bid on open items (bids must exceed the current highest bid).
- **Close Auctions**: Conclude an auction and declare a winner.
- **Show Sold Items**: View a history of all successfully closed auctions.

## How to Run

1. **Compile the code:**
   ```bash
   javac AuctionManagementSystem.java
   ```
2. **Run the application:**
   ```bash
   java AuctionManagementSystem
   ```

## Sample Output

```
========== AUCTION MANAGEMENT SYSTEM ==========
1. Add Item
2. View Items
3. Place Bid
4. Close Auction
5. Show Sold Items
6. Exit
Enter Choice: 1
Enter Item ID: 101
Enter Item Name: Vintage Watch
Enter Base Price: 500.00
Item Added Successfully!

========== AUCTION MANAGEMENT SYSTEM ==========
1. Add Item
2. View Items
3. Place Bid
4. Close Auction
5. Show Sold Items
6. Exit
Enter Choice: 3
Enter Item ID: 101
Enter Bidder Name: Shreyansh
Enter Bid Amount: 750.00
Bid Accepted!

========== AUCTION MANAGEMENT SYSTEM ==========
1. Add Item
2. View Items
3. Place Bid
4. Close Auction
5. Show Sold Items
6. Exit
Enter Choice: 2

------------------------------------------------------------
ID    Item            Base         Highest      Status
------------------------------------------------------------
101   Vintage Watch   500.00       750.00       Open

========== AUCTION MANAGEMENT SYSTEM ==========
1. Add Item
2. View Items
3. Place Bid
4. Close Auction
5. Show Sold Items
6. Exit
Enter Choice: 4
Enter Item ID: 101

Auction Closed Successfully!
Winner : Shreyansh
Winning Bid : 750.0

========== AUCTION MANAGEMENT SYSTEM ==========
1. Add Item
2. View Items
3. Place Bid
4. Close Auction
5. Show Sold Items
6. Exit
Enter Choice: 6
Thank You!
```
