# LinkedOut - A Marketplace Messaging App
___
This messaging app allows for the communication between sellers and their customers.

## Compiling and Running
___
Ensure these files are in the src directory:
1. `Message.java`
2. `MessageLog.java`
3. `Server.java`
4. `GUILibrary.java`
5. `AccountsManager.java`
6. `ServerThread.java`

Ensure these files are in the data package:
1. `Account.java`
2. `Customer.java`
3. `Seller.java`
4. `RequestData.java`



Open the Server class and hit run. Then open and run the GUILibrary class. Then you can interact with the program using 
the on-screen user interface. After creating accounts and running any functionality upon the first run, Accounts.csv 
will have updated with new changes.

## Submission Report
___
* Daniel Chindris submitted all necessary files on the Vocareum Workspace
* David Panek  submitted the Report on Brightspace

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
    * Constructor: `public Customer(String email, String pswd)`
        * Creates an instance of Customer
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
6. `Server.java`
    * Connects the Client to a new thread that handles all the processing of their requests.
        * Methods:
          * Main
            * connects the Client to the user and creates and runs a new thread for each user that handles their requests.
7. `GUILibrary.java`
    * Handles formatting and displaying the different windows of the GUI
    * Properties:
        * ` private RequestData sendData` - Holds the data for which command to execute and the necessary information for the request.
    * Constructor: `public GUILibrary()`
        * sets sendData to null
    * Methods:
        * `public void showWelcomeMessage()`
          * Displays the welcome message
        * `public void showThankYouMessage()`
          * Displays the ThankYou message
        * `public void showMainMenu()`
          * Displays the Main Menu
        * `public static void showSignUpMenu()`
          * Displays the Signup Menu
        * `public static boolean showLogInMenu()`
          * Displays the Log in  Menu
        * `public static void showEmailContainsBadCharacterError()`
          * Displays the error message when the email has bad characters such as spaces or commas
        * `public static void showPasswordCreationError()`
          * Displays the error message when the password has bad characters such as spaces or commas or is too short
        * `public static void showEmailNotFoundError()`
          * Displays the error for when the user’s email is not found 
        * `public static void showIncorrectPasswordError()`
          * Displays the error for when the password entered is incorrect
        * `public static void showAccountSignUpSuccess()`
          * Displays message that the user successfully created an account 
        * `public static void showAccountLogInSuccess()`
          * Displays message that the user successfully logged into an account
        * `public void showCustomerMainDashBoardPage(String customerName)`
          * Displays the customer’s main dashboard page
        * `public static void showStoresListPage()`
          * Displays the list of stores to message
        * `public static void showSellerSearchPage()`
          * Displays the page for the user to enter a seller to search for
        * `public static void showCustomerStatisticsPage()`
          * Displays the customers statistics
        * `public static void showCustomerSettingsPage()`
          * Displays the customers statistics
        * `public static void showCustomerLogOutPage()`
          * Displays the customer log out page
        * `public static void showSellerMainDashBoardPage()`
          * Displays the Seller’s main dashboard
        * `public static void showCreateNewStorePage()`
          * Displays the page that allows the seller to create a new store
        * `public static void showListOfCustomersPage()`
          * Displays the list of customers the seller can message
        * `public static void showCustomerSearchPage()`
          * Displays the page the allows the seller to search for a customer to message
        * `public static void showSellerStatisticsPage()`
          * Displays the sellers stats
        * `public static void showSellerSettingsPage()`
          * Displays the Seller’s settings
        * `public static void showSellerLogOutPage()`
          * Displays the seller’s log out page
        * `public void textAreaTest()`
        * `public RequestData getSendData()`
          * returns the sendData
        * `public void setSendData(RequestData sendData)`
          * changes sendData to match the user’s request
8. `AccountsManager.java`
    * Verifies and changes login information and deletes accounts.
    * Properties:
        * `private static AccountsManager instance;` - stores the instance of this class as a variable
    * Constructor: `private AccountsManager()`- allows the class to be initialized
        * Creates an instance of AccountsManager

    * Methods:
        * `public static synchronized AccountsManager getInstance()`
          * returns instance of class or creates it if none exists.
        * `public synchronized String verifyEmail(RequestData requestData)`
            * verifies the email of the user and returns a string stating the reason for it not being approved or being valid
        * ` public synchronized String createNewAccount(RequestData requestData)`
            * creates a new account for the user based on the info they stored in `requestData`
        * `public synchronized String logIn(RequestData requestData)`
            * verifies the user’s login credentials and returns a string of if they were able to log in ore the error if they weren’t
        * `public synchronized String changeEmail(RequestData requestData)`
            * changes the user’s email if the new one is not in use and records the change in the Accounts.csv file. 
            returns a string indicating if it was successful.
        * `public synchronized String changePassword(RequestData requestData))`
            * changes the user’s password if it is valid and records the change in the Accounts.csv file. Returns a 
              string indicating if it was successful.
        * `public synchronized String deleteAccount(RequestData requestData) `
            * Deletes the user’s account from the csv. Returns a string if it was successful or why it was not.
9. `RequestData.java`
   * Holds the user’s operation type, various user data such as email, password and account type.
   * Properties:
       * `private String commandType;`
       * `private String email;`
       * `private String newEmail;`
       * `private String password;`
       * `private String newPassword;`
       * `private String type;`
       * `private String store;`
       * `private String message; // (send & delete)`
       * `private String oldMessage;`
       * `private String newMessage;`
       * `private Seller seller;`
       * `private Customer customer;`
       * `private Account currentUser;`
       * `private Account recipient;`
       * `private String filename;`

   * Constructor: `public RequestData() `
       * Creates an instance of RequestData
   * Methods:
       * Getters and Setters for commandType, email, newEmail, password,newPassword, type, store, message, oldMessage, newMessage, customer, currentUser, recipient, filename.
10. `ServerThread.java`
    * Compiles messages between a seller and a customer and has methods regarding the editing, statistics, importing,
      and exporting of messaging
    * Properties:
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
