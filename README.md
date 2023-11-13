# LinkedOut - A Marketplace Messaging App
___
This messaging app allows for the communication between  sellers and their customers.

## Compiling and Running
___
Ensure these files are in the src directory:
1. `Account.java`
2. `Customer.java`
3. `Main.java`
4. `Message.java`
5. `MessageLog.java`
6. `Seller.java`

Open the Main class and hit run. You should be able to interact with the program with your keyboard and screen
(`System.out`). After creating accounts and running any functionality upon first run, Accounts.csv 

## Submission Report
___
* Daniel Chindris submitted all necessary files on the Vocareum Workspace
* Adya Pattanaik submitted the Report on Brightspace

## Description
___
1. `Account.java`
    * The base user type - Extended by both the `Seller.java` and `Customer.java` class 
    * Properties: 
      * `String email` - The unique identifier for each account
      * `String password` - A key to log in to the account
      * `String type` - Used to identify the type of account (seller or customer)
    * Constructor: `public Account(String email, String, password, String type)`
      * Creates an instance of the Account class 
    * Methods:
      * `public void storeAccountDetails()`
        * stores all the current Account's details in the `Account.csv`
      * Getters and Setters for all properties
2. `Customer.java`
    * Contains the properties and methods needed for a Customer object - Extends `Account.java`
    * Properties: 
      * `ArrayList<String> stores` - list of stores this customer has messaged
      * `private ArrayList<Integer> numMSG` - The number of messages sent to each store, (each store represented by 
        the index)
      * `private ArrayList<HashMap> maps` - An ArrayList of Hashmaps, each index corresponding to a store and each 
        map representing the number of occurrences of each words sent by the customer to each store
    * Constructor: `public Customer(String email, String pswd)`
      * Creates an instance of customer
    * Methods
      * Getters for `numMSG`, `maps`, `stores`
      * `public void addMSG(int indexOfStore, int numMessage)`
        * increases the number of messages sent to the given store
      * `public void addStore(String storeName)`
        * adding another store a customer can access
3. `Seller.java`
   * Contains the properties and methods needed for a Seller object - Extends `Account.java`
   * Properties:
     * `ArrayList<String> stores` - The list of stores that this Seller owns
   * Constructor: `public Seller(String email, String password)`
     * Creates an instance of Seller
   * Methods:
     * Getter for `stores`
     * `public void addStore(String storeName)`
       * Adds a store to the `stores` list and updates the Accounts.csv and updates the static `stores` variable
4. `Message.java`
   * Represents each individual message sent and received, accounting for any changes made and how they're viewed on 
     each end
    * Properties:
      * `private final String senderEmail` - Email of the sender of this message
      * `private final String receiverEmail` - Email of the recipient of this message
      * `private final long timestamp` - Time this message was sent
      * `private String senderView` - How the sender views the message
      * `private String receiverView` - How the recipient views the message
      * `private boolean edited` - To indicate whether this message has been edited or not
    * Constructor: `public Message(String senderEmail, String receiverEmail,
      String senderView, String receiverView, long timestamp,
      Boolean edited)`
      * Creates an instance of the Message class
    * Methods:
      * Getters for `senderEmail`, `senderView`, `receiverEmail`, `receiverView`, `timestamp`
      * `public void editMessage(String newMessage)`
        * Edits the message for both the sender and receiver given a new message
      * `public String toCSVFormat(String requesterEmail)`
        * Returns the data of this Message as viewed by the `requesterEmail` as a `String` in the format of the 
          `MessageLog.csv`
      * `public String toCSVFormat()`
        * Returns the data of this Message as viewed by both the sender and recipient as a `String` in the format 
          of the `MessageLog.csv`
5. `MessageLog.java`
   * Compiles messages between a seller and a customer and has methods regarding the editing, statistics, importing, 
     and exporting of messaging
    * Properties:
      * `private static ArrayList<String> stores` - The list of every store created
      * `private static ArrayList<Integer> numMSG` - num of messages each store has received, keeps track of the 
        number of messages each store has received for the stats page
      * `private static ArrayList<Customer> customers` - every customer that has ever been created used to hold 
        every store a customer has message,how many times that customer has messaged the store and the most common 
        words in the messages
      * `private static ArrayList<Seller> sellers` - every seller that has ever been created
      * `private ArrayList<Message> messages` - Every instance of Message in this messageLog
    * Constructor: `public MessageLog(ArrayList<Message> messages, String store,
      Customer customer, Seller seller)`
      * Creates an instance of MessageLog
    * Methods:
      * Getter and Setter for `Messages`
      * `public static void addStore(String store)`
        * adds the given store to the universal list `stores`
      * `public void printLog()`
        * prints out this MessageLog to `System.out`
      * `public void sendMessage(String rawMsg, Customer sender, Seller receiver, String store)`
        * Customer sends a message to the store and seller and updates the MessageLog.csv file appropriately
      * `public void sendMessage(String rawMsg, Customer sender, Seller receiver)`
        * Customer sends a message directly to a seller and updates the MessageLog.csv file appropriately
      * `public void sendMessage(String rawMsg, Seller sender, Customer receiver)`
         * Seller sends a message to the customer and updates the MessageLog.csv file appropriately
      * `public String deleteMessage(String rawMsg, String senderEmail, String receiverEmail)`
        * Deletes the message for the sender and updates the MessageLog.csv file appropriately, returning a string 
          indicating whether the deletion was successful or not
      * `public String editMessage(String oldMsg, String rawMsg, String user1email, String user2email)`
        * Edits the message for both the sender and recipient and updates the MessageLog.csv file appropriately, 
          returning a String indicating whether the edit was successful or not
      * `public void updateMessages()`
        * Reads the MessageLog.csv file to populate/update the `messages` ArrayList
      * `public void printMessages(Account user1, Account user2)`
        * Prints the message log between a customer and seller to `System.out`
      * `public boolean importMessages(String fileName)`
        * Imports a message log through a txt file
      * `public String exportMessages(Account user1, Account user2)`
        * Exports a message log as a csv file and returns the filename
      * `public String getStats(Seller seller)`
        * Returns the stats for a given seller
      * `public String getStats(Customer cust)`
        * Returns the stats for a given customer
      * `public String sortDashboard(Seller seller)`
        * Returns the sorted stats for the seller
      * `public String sortDashboard(Customer cust)`
        * Returns the sorted stats for the customer
      * `public ArrayList<String> sort_Store(ArrayList<String> stores1, ArrayList<Integer> nums)`
        * A helper method that returns an Arraylist of all stores sorted by their words received
6. `Main.java`
   * handles the user interaction via `Scanner` and is the main vehicle behind the Messaging System by utilizing the 
     other classes.
    


