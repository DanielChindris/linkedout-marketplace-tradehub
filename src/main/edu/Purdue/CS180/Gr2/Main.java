package edu.Purdue.CS180.Gr2;

import edu.Purdue.CS180.Gr2.data.Account;
import edu.Purdue.CS180.Gr2.data.Customer;
import edu.Purdue.CS180.Gr2.data.Seller;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        try (PrintWriter pw = new PrintWriter(new FileWriter("data/Accounts.csv", true), true)) {
            pw.write("");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter("data/output", true), true)) {
            pw.write("");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter("data/temp.csv", true), true)) {
            pw.write("");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        boolean connected = true;
        //ArrayList<data.Account> accounts = new ArrayList<data.Account>();

        System.out.println("Welcome to the LinkedOut, " +
                "the ONLY messaging software that connects " +
                "REAL customers with REAL sellers!\n");
        while (connected) {
            System.out.println("Welcome to the MAIN MENU! To gain access to the Marketplace, " +
                    "either: (1) sign up, (2) log in, or (3) disconnect!");
            System.out.println("Enter 1 to sign up (create a new account).\n" +
                    "Enter 2 to log into an existing account.\n" +
                    "Enter 3 to disconnect.");
            String account = s.nextLine();


            //data.Account Creation

            if (account.equals("1")) {
                boolean uniqueAccount = false;
                while (!uniqueAccount) {
                    System.out.println("Please enter your email. Emails can not contain spaces or commas:");
                    String email = s.nextLine();
                    boolean badEmail = true;

                    while (badEmail) {
                        if (email.contains(" ") || email.contains(",")) {
                            System.out.println("Spaces and/or commas are not permitted for email creation, please try again.");
                            email = s.nextLine();
                        } else {
                            badEmail = false;
                        }
                    }

                    boolean invalidEmail = false;
                    try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                        String line;
                        while ((line = acr.readLine()) != null) {
                            String[] accountEmail = line.split(",");
                            if (accountEmail[0].equals(email)) {
                                System.out.println("Error: Email already in use! Try logging into the existing data.Account!" +
                                        "\nReturning to edu.Purdue.CS180.Gr2.Main Menu...");
                                invalidEmail = true;
                                break;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (invalidEmail) {
                        break;
                    }
                    //Important Note: There should be a validation sequence
                    //right after the user inputs their email to check if
                    //An email of the exact same name already exists!

                    System.out.println("Please enter your password. Passwords should be between 3-14 characters and should not contain spaces or commas!");
                    String password = s.nextLine();

                    boolean validPassword = false;
                    while (!validPassword) {
                        if (password.contains(" ") || password.contains(",")) {
                            System.out.println("Spaces and/or commas are not permitted for password creation, please try again.");
                            password = s.nextLine();
                        } else if (password.length() < 3) {
                            System.out.println("Password is Too Short! Please try again.");
                            password = s.nextLine();
                        } else if (password.length() > 14) {
                            System.out.println("Password is Too Long! Please try again!");
                            password = s.nextLine();
                        } else {
                            System.out.println("Password validated! Continuing...");
                            validPassword = true;
                        }
                    }
                    System.out.println("Please choose your user type:\nEnter 1 for: data.Customer\nEnter 2 for: data.Seller");
                    String userType = s.nextLine();
                    while (true) {
                        if (userType.equals("1")) {
                            Account newCustomer = new Customer(email, password);
                            newCustomer.storeAccountDetails();
                            //accounts.add(newCustomer);
                            uniqueAccount = true;
                            System.out.println("New data.Customer data.Account successfully created!\n" +
                                    "Returning to main menu...\n");
                            break;
                        } else if (userType.equals("2")) {
                            Account newSeller = new Seller(email, password);
                            newSeller.storeAccountDetails();
                            uniqueAccount = true;
                            System.out.println("New data.Seller data.Account successfully created!\n" +
                                    "Returning to main menu...\n");
                            break;
                        } else {
                            System.out.println("Please Enter either 1 for data.Customer or 2 for data.Seller!");
                            userType = s.nextLine();
                        }
                    }
                }
                //Logging In
            } else if (account.equals("2")) {
                boolean emailNotFound = true;
                boolean passWordNotFound = true;
                boolean loggedIn = true;
                boolean accountFound = false;
                String email = "";
                String password = "";
                String userType = "";

                String line;
                while (!accountFound) {

                    try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                        System.out.println("Please enter your email or Enter (1) to return to main menu:");
                        email = s.nextLine();

                        //Important Note: There should be a validation sequence
                        //right after the user inputs their email to check if
                        //An email of the exact same name already exists!

                        if (email.equals("1")) {
                            System.out.println("Returning to edu.Purdue.CS180.Gr2.Main Menu...");
                            break;
                        }


                        while ((line = acr.readLine()) != null) {
                            String[] accountElements = line.split(",");
                            if (accountElements[0].equals(email)) {
                                System.out.println("Email found!");
                                emailNotFound = false;
                                System.out.println("Please enter your password:");
                                boolean correctPassword = false;
                                while (!correctPassword) {
                                    password = s.nextLine();
                                    if (password.equals(accountElements[1])) {
                                        if (accountElements[2].equals("data.Customer")) {
                                            userType = "data.Customer";
                                            //currentUser = new data.Customer(email, password);
                                        } else if (accountElements[2].equals("data.Seller")) {
                                            userType = "data.Seller";
                                            //currentUser = new data.Seller(email, password);
                                        }
                                        System.out.println("Welcome \"" + accountElements[0] + "\"!");
                                        loggedIn = true;
                                        passWordNotFound = false;
                                        break;
                                    } else {
                                        System.out.println("Incorrect Password! Would you like to (1) Try Again or (2) Return to edu.Purdue.CS180.Gr2.Main Menu?");
                                        System.out.println("Enter 1 to try again:\n" +
                                                "Enter 2 to return to edu.Purdue.CS180.Gr2.Main Menu:");
                                        String wrongPass = s.nextLine();
                                        if (wrongPass.equals("1")) {
                                            System.out.println("Please Try Again.");
                                        } else if (wrongPass.equals("2")) {
                                            break;
                                        } else {
                                            System.out.println("Invalid Selection Error!");
                                            break;
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (emailNotFound) {
                        System.out.println("There is no existing account with that email!\n" +
                                "Returning to edu.Purdue.CS180.Gr2.Main Menu...");
                        break;
                    } else if (passWordNotFound) {
                        System.out.println("Returning to edu.Purdue.CS180.Gr2.Main Menu...");
                        break;
                    }


                    //data.Account Login Success --> Primary Functions!!!
                    while (loggedIn) {
                        if (userType.equals("data.Customer")) {
                            Customer currentUser = new Customer(email, password); //
                            System.out.println("Welcome to your edu.Purdue.CS180.Gr2.Main Dashboard: \"" + currentUser.getEmail() + "\"!" +
                                    "\nTo View Stores: 1" +
                                    "\nTo Search for a specific data.Seller: 2" +
                                    "\nTo View Statistics: 3" +
                                    "\nTo View Settings: 4" +
                                    "\nTo Log out: 5");
                            String dashBoardSelection = s.nextLine();
                            if (dashBoardSelection.equals("1")) {
                                ArrayList<String> allCurrentStores = new ArrayList<>();
                                String storeSellerEmail = "";
                                String storeSellerPassword = "";
                                boolean noStores = true;

                                System.out.println("Here are all of the stores in the Marketplace:");
                                try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                    String next;
                                    while ((next = acr.readLine()) != null) {
                                        String[] sellerInfo = next.split(",");
                                        if (sellerInfo[2].equals("data.Seller")) {
                                            noStores = false;
                                            if (!sellerInfo[3].equals("-")) {
                                                String[] everyStore = sellerInfo[3].split(";");
                                                for (int i = 0; i < everyStore.length; i++) {
                                                    if (!everyStore[i].equals(" ")) {
                                                        System.out.println(everyStore[i].substring(1));
                                                        allCurrentStores.add(everyStore[i].substring(1));
                                                    }
                                                }
                                            } else {
                                                System.out.println("No Stores for \"" + sellerInfo[0] + "\" yet!");
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                if (noStores) {
                                    System.out.println("There are no stores in the MarketPlace!(YET)" +
                                            "\nReturning to the Dashboard...\n");
                                } else {
                                    System.out.println("Please Enter the name of the Store you want " +
                                            "to edu.Purdue.CS180.Gr2.Message or Return to Dashboard!" +
                                            "\nEnter 1 to return to the Dashboard:");
                                    String store = s.nextLine();
                                    boolean storeNotFound = true;

                                    for (int i = 0; i < allCurrentStores.size(); i++) {
                                        if (store.equals("1")) {
                                            System.out.println("Returning to the Dashboard...");
                                            storeNotFound = false;
                                            break;
                                        }
                                        if (store.equals(allCurrentStores.get(i))) {
                                            storeNotFound = false;
                                            try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                                String next;
                                                while ((next = acr.readLine()) != null) {
                                                    String[] sellerInfo = next.split(",");
                                                    if (sellerInfo[3].contains(store)) {
                                                        storeSellerEmail = sellerInfo[0];
                                                        storeSellerPassword = sellerInfo[1];
                                                    }
                                                }
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                            Seller recipient = new Seller(storeSellerEmail, storeSellerPassword);


                                            //Create the edu.Purdue.CS180.Gr2.Message log
                                            MessageLog messageLog = new MessageLog();


                                            System.out.println("\"" + store + "\" Selected!" +
                                                    "\nHere is your Conservation History with " + recipient.getEmail() + ":\n");
                                            //call printMessages
                                            messageLog.getMessages(currentUser.getEmail(), recipient.getEmail());

                                            System.out.println("\nHere are your options:" +
                                                    "\nEnter 1 to create and send a new edu.Purdue.CS180.Gr2.Message:" +
                                                    "\nEnter 2 to edit a edu.Purdue.CS180.Gr2.Message:" +
                                                    "\nEnter 3 to delete a edu.Purdue.CS180.Gr2.Message:" +
                                                    "\nEnter 4 to export the edu.Purdue.CS180.Gr2.Message Log to a .csv file:" +
                                                    "\nEnter 5 to import a .txt file to your edu.Purdue.CS180.Gr2.Message Log:" +
                                                    "\nEnter 6 to Return to the Dashboard:");
                                            String messageLogOption = s.nextLine();

                                            if (messageLogOption.equals("1")) {
                                                System.out.println("Please enter the message you would like to send. Commas will be converted into semicolons:");
                                                String message = s.nextLine();
                                                messageLog.sendMessage(message, currentUser, recipient, store);
                                                System.out.println("edu.Purdue.CS180.Gr2.Message Sent!" +
                                                        "\nReturning to the Dashboard...\n");
                                            } else if (messageLogOption.equals("2")) {
                                                System.out.println("Please enter the message you would like to edit:");
                                                String oldMessage = s.nextLine();
                                                System.out.println("Please enter the new message to replace the old message:");
                                                String newMessage = s.nextLine();
                                                System.out.println(messageLog.editMessage(oldMessage, newMessage, currentUser.getEmail(), recipient.getEmail()) + "\n");
                                            } else if (messageLogOption.equals("3")) {
                                                System.out.println("Please enter the message you would like to delete:");
                                                String message = s.nextLine();

                                                if (messageLog.deleteMessage(message, currentUser.getEmail(), recipient.getEmail())) {
                                                    System.out.println("edu.Purdue.CS180.Gr2.Message Deleted!");
                                                } else {
                                                    System.out.println("edu.Purdue.CS180.Gr2.Message Not Found!");
                                                }

                                            } else if (messageLogOption.equals("4")) {
                                                String filename = messageLog.exportMessages(currentUser.getEmail(), recipient.getEmail());
                                                System.out.println("Your conservation has been exported successfully to the file called: " + filename);

                                            } else if (messageLogOption.equals("5")) {
                                                System.out.println("Please enter the filename of the .txt file you would like to import:");
                                                String filename = s.nextLine();
                                                boolean imported = messageLog.importMessages(filename);
                                                if (imported) {
                                                    System.out.println("Successfully imported \"" + filename + "\"!");
                                                } else {
                                                    System.out.println("Import Unsuccessful!");
                                                }
                                            } else if (messageLogOption.equals("6")) {
                                                System.out.println("Returning to the Dashboard...");
                                            } else {
                                                System.out.println("Error: Invalid selection, please enter an Integer from 1-5!" +
                                                        "\nReturning to the Dashboard...\n");
                                            }
                                        }
                                    }
                                    if (storeNotFound) {
                                        System.out.println("ERROR: The store name you entered is incorrect or does not exist!" +
                                                "\nReturning to edu.Purdue.CS180.Gr2.Main Dashboard...");
                                    }
                                }

                                //read through the Accounts
                            } else if (dashBoardSelection.equals("2")) {
                                String sellerPassword = "";
                                boolean noSellers = true;
                                System.out.println("Enter the Email of the data.Seller you would like to message:");
                                String sellerEmail = s.nextLine();

                                try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                    String next;
                                    while ((next = acr.readLine()) != null) {
                                        String[] sellerInfo = next.split(",");
                                        if (sellerInfo[0].equals(sellerEmail)) {
                                            noSellers = false;
                                            sellerPassword = sellerInfo[1];
                                        }
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                if (noSellers) {
                                    System.out.println("There are no Sellers in the MarketPlace with that Email!" +
                                            "\nReturning to the Dashboard...\n");
                                } else {
                                    Seller recipient = new Seller(sellerEmail, sellerPassword);


                                    //Create the edu.Purdue.CS180.Gr2.Message log
                                    MessageLog messageLog = new MessageLog();


                                    System.out.println("\"" + sellerEmail + "\" Selected!" +
                                            "\nHere is your Conservation History with " + recipient.getEmail() + ":\n");
                                    //call printMessages
                                    messageLog.getMessages(currentUser.getEmail(), recipient.getEmail());

                                    System.out.println("\nHere are your options:" +
                                            "\nEnter 1 to create and send a new edu.Purdue.CS180.Gr2.Message:" +
                                            "\nEnter 2 to edit a edu.Purdue.CS180.Gr2.Message:" +
                                            "\nEnter 3 to delete a edu.Purdue.CS180.Gr2.Message:" +
                                            "\nEnter 4 to export the edu.Purdue.CS180.Gr2.Message Log to a .csv file:" +
                                            "\nEnter 5 to import a .txt file to your edu.Purdue.CS180.Gr2.Message Log:" +
                                            "\nEnter 6 to Return to the Dashboard:");
                                    String messageLogOption = s.nextLine();
                                    if (messageLogOption.equals("1")) {
                                        System.out.println("Please enter the message you would like to send. Commas will be converted into semicolons:");
                                        String message = s.nextLine();
                                        messageLog.sendMessage(message, currentUser, recipient);
                                        System.out.println("edu.Purdue.CS180.Gr2.Message Sent!" +
                                                "\nReturning to the Dashboard...\n");
                                    } else if (messageLogOption.equals("2")) {
                                        System.out.println("Please enter the message you would like to edit:");
                                        String oldMessage = s.nextLine();
                                        System.out.println("Please enter the new message to replace the old message:");
                                        String newMessage = s.nextLine();
                                        System.out.println(messageLog.editMessage(oldMessage, newMessage, currentUser.getEmail(), recipient.getEmail()) + "\n");
                                    } else if (messageLogOption.equals("3")) {
                                        System.out.println("Please enter the message you would like to delete:");
                                        String message = s.nextLine();
                                        System.out.println(messageLog.deleteMessage(message, currentUser.getEmail(), recipient.getEmail()) + "\n");

                                    } else if (messageLogOption.equals("4")) {
                                        String filename = messageLog.exportMessages(currentUser.getEmail(), recipient.getEmail());
                                        System.out.println("Your conservation has been exported successfully to the file called: " + filename);

                                    } else if (messageLogOption.equals("5")) {
                                        System.out.println("Please enter the filename of the .txt file you would like to import:");
                                        String filename = s.nextLine();
                                        boolean imported = messageLog.importMessages(filename);
                                        if (imported) {
                                            System.out.println("Successfully imported \"" + filename + "\"!");
                                        } else {
                                            System.out.println("Import Unsuccessful!");
                                        }
                                    } else if (messageLogOption.equals("6")) {
                                        System.out.println("Returning to the Dashboard...");
                                    } else {
                                        System.out.println("Error: Invalid selection, please enter an Integer from 1-5!" +
                                                "\nReturning to the Dashboard...\n");
                                    }
                                }

                            } else if (dashBoardSelection.equals("3")) {
                                System.out.println("Welcome to the stats page!" +
                                        "\nEnter 1 to View Stats:" +
                                        "\nEnter 2 to Sort Stats:" +
                                        "\nEnter 3 to Return to the Dashboard:");
                                String statsSelection = s.nextLine();
                                if (statsSelection.equals("1")) {
                                    MessageLog statsLog = new MessageLog();
                                    System.out.println(statsLog.getStats(currentUser));
                                } else if (statsSelection.equals("2")) {
                                    MessageLog statsLog = new MessageLog();
                                    System.out.println(statsLog.sortDashboard(currentUser));
                                } else if (statsSelection.equals("3")) {
                                    System.out.println("Returning to the Dashboard...");
                                } else {
                                    System.out.println("Error: Invalid Input! Please enter an Integer 1-2!" +
                                            "\nReturning to the Dashboard...\n");
                                }
                            } else if (dashBoardSelection.equals("4")) {
                                System.out.println("Welcome to the settings tab!" +
                                        "\nTo change your Email: 1" +
                                        "\nTo change your Password: 2" +
                                        "\nTo delete your account: 3" +
                                        "\nTo go back to the Dashboard: 4");
                                String settingsSelection = s.nextLine();
                                if (settingsSelection.equals("1")) {
                                    ArrayList<String> contentsOfCSV = new ArrayList<>();
                                    String newEmail = "";
                                    System.out.println("Please input your new Email:");
                                    newEmail = s.nextLine();
                                    boolean invalidEmail = false;
                                    boolean cleared = false;

                                    while (!invalidEmail) {
                                        if (cleared) {
                                            break;
                                        }
                                        try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                            try (BufferedReader ecr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                                String l;
                                                while ((l = ecr.readLine()) != null) {
                                                    String[] accountEmail = l.split(",");
                                                    if (accountEmail[0].equals(newEmail)) {
                                                        System.out.println("Error: Email already in use! Try logging into the existing data.Account!" +
                                                                "\nReturning to the Dashboard...\n");
                                                        invalidEmail = true;
                                                        break;
                                                    }
                                                }
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                            if (invalidEmail) {
                                                break;
                                            } else {
                                                cleared = true;
                                            }

                                            String next;
                                            while ((next = acr.readLine()) != null) {
                                                String[] accountInfo = next.split(",");
                                                for (int i = 0; i < accountInfo.length; i++) {
                                                    if (accountInfo[i].equals(currentUser.getEmail())) {
                                                        //File f = new File("Accounts.csv");
                                                        contentsOfCSV.add(newEmail);

                                                    } else {
                                                        contentsOfCSV.add(accountInfo[i]);
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }

                                        try (FileWriter pw = new FileWriter(new File("data/Accounts.csv"))) {
                                            for (int i = 0; i < contentsOfCSV.size(); i++) {
                                                if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                                                    pw.write(contentsOfCSV.get(i));
                                                    pw.write("\n");
                                                } else {
                                                    pw.write(contentsOfCSV.get(i) + ",");
                                                }
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                        System.out.println("Email Successfully changed to: " + newEmail +
                                                "\nPlease Log In again with the new Email!");
                                        loggedIn = false;
                                    }


                                } else if (settingsSelection.equals("2")) {


                                    ArrayList<String> contentsOfCSV = new ArrayList<>();
                                    String newPassword = "";
                                    try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                        String next;
                                        while ((next = acr.readLine()) != null) {
                                            String[] accountInfo = next.split(",");
                                            for (int i = 0; i < accountInfo.length; i++) {
                                                if (accountInfo[i].equals(currentUser.getPassword()) && accountInfo[0].equals(currentUser.getEmail())) {
                                                    System.out.println("Please input your new Password:");
                                                    newPassword = s.nextLine();
                                                    contentsOfCSV.add(newPassword);

                                                } else {
                                                    contentsOfCSV.add(accountInfo[i]);
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    try (FileWriter pw = new FileWriter(new File("data/Accounts.csv"))) {
                                        for (int i = 0; i < contentsOfCSV.size(); i++) {
                                            if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                                                pw.write(contentsOfCSV.get(i));
                                                pw.write("\n");
                                            } else {
                                                pw.write(contentsOfCSV.get(i) + ",");
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    System.out.println("Password Successfully changed to: " + newPassword +
                                            "\nPlease Log In again with the new Password!");
                                    loggedIn = false;


                                } else if (settingsSelection.equals("3")) {

                                    ArrayList<String> contentsOfCSV = new ArrayList<>();
                                    try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                        String next;
                                        while ((next = acr.readLine()) != null) {
                                            String[] accountInfo = next.split(",");
                                            for (int i = 0; i < 4; i++) {
                                                if (!(accountInfo[0].equals(currentUser.getEmail()) &&
                                                        accountInfo[1].equals(currentUser.getPassword()) &&
                                                        accountInfo[2].equals(currentUser.getType()) &&
                                                        accountInfo[3].contains("-"))) {
                                                    contentsOfCSV.add(accountInfo[i]);
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    try (FileWriter pw = new FileWriter(new File("data/Accounts.csv"))) {
                                        for (int i = 0; i < contentsOfCSV.size(); i++) {
                                            if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                                                pw.write(contentsOfCSV.get(i));
                                                pw.write("\n");
                                            } else {
                                                pw.write(contentsOfCSV.get(i) + ",");
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    System.out.println("data.Account Successfully Deleted!" +
                                            "\nPlease Log In again with a new data.Account!");
                                    loggedIn = false;

                                } else if (settingsSelection.equals("4")) {
                                    System.out.println("\nReturning to the Dashboard...\n");
                                } else {
                                    System.out.println("Please enter an Integer from 1-3 to select one of the options!" +
                                            "\nReturning to the Dashboard...\n");
                                }


                            } else if (dashBoardSelection.equals("5")) {
                                System.out.println("logging out of your account...");
                                accountFound = true;
                                break;
                            } else {
                                System.out.println("Please enter an Integer from 1-5 to select one of the options!");
                            }


                        } else if (userType.equals("data.Seller")) {
                            Seller currentUser = new Seller(email, password);
                            System.out.println("Welcome to your edu.Purdue.CS180.Gr2.Main Dashboard: \"" + currentUser.getEmail() + "\"!" +
                                    "\nTo Create a new Store: 1" +
                                    "\nTo View a List of Customers to edu.Purdue.CS180.Gr2.Message: 2" +
                                    "\nTo Search for a specific data.Customer: 3" +
                                    "\nTo View Statistics: 4" +
                                    "\nTo View Settings: 5" +
                                    "\nTo Log Out: 6");
                            String dashBoardSelection = s.nextLine();
                            if (dashBoardSelection.equals("1")) {
                                System.out.println("Enter the name of the store you would like to create:");
                                String storeName = s.nextLine();
                                currentUser.addStore(storeName);
                                System.out.println("New Store Successfully Created!" +
                                        "\nReturning to the Dashboard...\n");

                                //read through the Accounts
                            } else if (dashBoardSelection.equals("2")) {
                                ArrayList<String> allCurrentCustomers = new ArrayList<>();
                                String customerEmail = "";
                                String customerPassword = "";
                                boolean noCustomers = true;

                                System.out.println("Here are all of the Customers in the Marketplace:");
                                try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                    String next;
                                    while ((next = acr.readLine()) != null) {
                                        String[] sellerInfo = next.split(",");
                                        if (sellerInfo[2].equals("data.Customer")) {
                                            System.out.println(sellerInfo[0]);
                                            allCurrentCustomers.add(sellerInfo[0]);
                                            noCustomers = false;
                                        }
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                if (noCustomers) {
                                    System.out.println("There are no Customers in the MarketPlace!(YET)" +
                                            "\nReturning to the Dashboard...\n");
                                } else {
                                    System.out.println("\nPlease Enter the name of the data.Customer you want " +
                                            "to edu.Purdue.CS180.Gr2.Message or Return to Dashboard!" +
                                            "\nEnter 1 to return to the Dashboard:");
                                    String customer = s.nextLine();
                                    boolean customerNotFound = true;

                                    for (int i = 0; i < allCurrentCustomers.size(); i++) {
                                        if (customer.equals("1")) {
                                            System.out.println("Returning to the Dashboard...");
                                            customerNotFound = false;
                                            break;
                                        }
                                        if (customer.equals(allCurrentCustomers.get(i))) {
                                            customerNotFound = false;
                                            try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                                String next;
                                                while ((next = acr.readLine()) != null) {
                                                    String[] customerInfo = next.split(",");
                                                    if (customerInfo[0].equals(customer)) {
                                                        customerEmail = customerInfo[0];
                                                        customerPassword = customerInfo[1];
                                                    }
                                                }
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                            Customer recipient = new Customer(customerEmail, customerPassword);
                                            //Create the edu.Purdue.CS180.Gr2.Message log
                                            MessageLog messageLog = new MessageLog();
                                            System.out.println("\"" + customer + "\" Selected!" +
                                                    "\nHere is your Conservation History with " + recipient.getEmail() + ":\n");
                                            //call printMessages
                                            messageLog.getMessages(currentUser.getEmail(), recipient.getEmail());

                                            System.out.println("\nHere are your options:" +
                                                    "\nEnter 1 to create and send a new edu.Purdue.CS180.Gr2.Message:" +
                                                    "\nEnter 2 to edit a edu.Purdue.CS180.Gr2.Message:" +
                                                    "\nEnter 3 to delete a edu.Purdue.CS180.Gr2.Message:" +
                                                    "\nEnter 4 to export the edu.Purdue.CS180.Gr2.Message Log to a .csv file:" +
                                                    "\nEnter 5 to import a .txt file to your edu.Purdue.CS180.Gr2.Message Log:" +
                                                    "\nEnter 6 to Return to the Dashboard:");
                                            String messageLogOption = s.nextLine();

                                            if (messageLogOption.equals("1")) {
                                                System.out.println("Please enter the message you would like to send. Commas will be converted into semicolons:");
                                                String message = s.nextLine();
                                                messageLog.sendMessage(message, currentUser, recipient);
                                                System.out.println("edu.Purdue.CS180.Gr2.Message Sent!" +
                                                        "\nReturning to the Dashboard...\n");
                                            } else if (messageLogOption.equals("2")) {
                                                System.out.println("Please enter the message you would like to edit:");
                                                String oldMessage = s.nextLine();
                                                System.out.println("Please enter the new message to replace the old message:");
                                                String newMessage = s.nextLine();
                                                System.out.println(messageLog.editMessage(oldMessage, newMessage, currentUser.getEmail(), recipient.getEmail()) + "\n");
                                            } else if (messageLogOption.equals("3")) {
                                                System.out.println("Please enter the message you would like to delete:");
                                                String message = s.nextLine();
                                                System.out.println(messageLog.deleteMessage(message, currentUser.getEmail(), recipient.getEmail()) + "\n");

                                            } else if (messageLogOption.equals("4")) {
                                                String filename = messageLog.exportMessages(currentUser.getEmail(), recipient.getEmail());
                                                System.out.println("Your conservation has been exported successfully to the file called: " + filename);

                                            } else if (messageLogOption.equals("5")) {
                                                System.out.println("Please enter the filename of the .txt file you would like to import:");
                                                String filename = s.nextLine();
                                                boolean imported = messageLog.importMessages(filename);
                                                if (imported) {
                                                    System.out.println("Successfully imported \"" + filename + "\"!");
                                                } else {
                                                    System.out.println("Import Unsuccessful!");
                                                }

                                            } else if (messageLogOption.equals("6")) {
                                                System.out.println("Returning to the Dashboard...");
                                            } else {
                                                System.out.println("Error: Invalid selection, please enter an Integer from 1-5!" +
                                                        "\nReturning to the Dashboard...\n");
                                            }
                                        }
                                    }
                                    if (customerNotFound) {
                                        System.out.println("ERROR: The data.Customer you entered is incorrect or does not exist!" +
                                                "\nReturning to edu.Purdue.CS180.Gr2.Main Dashboard...");
                                    }
                                }
                            } else if (dashBoardSelection.equals("3")) {
                                String customerPassword = "";
                                boolean noCustomers = true;
                                System.out.println("Enter the Email of the data.Customer you would like to message:");
                                String customerEmail = s.nextLine();

                                try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                    String next;
                                    while ((next = acr.readLine()) != null) {
                                        String[] sellerInfo = next.split(",");
                                        if (sellerInfo[0].equals(customerEmail)) {
                                            noCustomers = false;
                                            customerPassword = sellerInfo[1];
                                        }
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                if (noCustomers) {
                                    System.out.println("There are no Customers in the MarketPlace with that Email!" +
                                            "\nReturning to the Dashboard...\n");
                                } else {
                                    Customer recipient = new Customer(customerEmail, customerPassword);


                                    //Create the edu.Purdue.CS180.Gr2.Message log
                                    MessageLog messageLog = new MessageLog();


                                    System.out.println("\"" + customerEmail + "\" Selected!" +
                                            "\nHere is your Conservation History with " + recipient.getEmail() + ":\n");
                                    //call printMessages
                                    messageLog.getMessages(currentUser.getEmail(), recipient.getEmail());

                                    System.out.println("\nHere are your options:" +
                                            "\nEnter 1 to create and send a new edu.Purdue.CS180.Gr2.Message:" +
                                            "\nEnter 2 to edit a edu.Purdue.CS180.Gr2.Message:" +
                                            "\nEnter 3 to delete a edu.Purdue.CS180.Gr2.Message:" +
                                            "\nEnter 4 to export the edu.Purdue.CS180.Gr2.Message Log to a .csv file:" +
                                            "\nEnter 5 to import a .txt file to your edu.Purdue.CS180.Gr2.Message Log:" +
                                            "\nEnter 6 to Return to the Dashboard:");
                                    String messageLogOption = s.nextLine();
                                    if (messageLogOption.equals("1")) {
                                        System.out.println("Please enter the message you would like to send. Commas will be converted into semicolons:");
                                        String message = s.nextLine();
                                        messageLog.sendMessage(message, currentUser, recipient);
                                        System.out.println("edu.Purdue.CS180.Gr2.Message Sent!" +
                                                "\nReturning to the Dashboard...\n");
                                    } else if (messageLogOption.equals("2")) {
                                        System.out.println("Please enter the message you would like to edit:");
                                        String oldMessage = s.nextLine();
                                        System.out.println("Please enter the new message to replace the old message:");
                                        String newMessage = s.nextLine();
                                        System.out.println(messageLog.editMessage(oldMessage, newMessage, currentUser.getEmail(), recipient.getEmail()) + "\n");
                                    } else if (messageLogOption.equals("3")) {
                                        System.out.println("Please enter the message you would like to delete:");
                                        String message = s.nextLine();
                                        System.out.println(messageLog.deleteMessage(message, currentUser.getEmail(), recipient.getEmail())+ "\n");

                                    } else if (messageLogOption.equals("4")) {
                                        String filename = messageLog.exportMessages(currentUser.getEmail(), recipient.getEmail());
                                        System.out.println("Your conservation has been exported successfully to the file called: " + filename);

                                    } else if (messageLogOption.equals("5")) {
                                        System.out.println("Please enter the filename of the .txt file you would like to import:");
                                        String filename = s.nextLine();
                                        boolean imported = messageLog.importMessages(filename);
                                        if (imported) {
                                            System.out.println("Successfully imported \"" + filename + "\"!");
                                        } else {
                                            System.out.println("Import Unsuccessful!");
                                        }

                                    } else if (messageLogOption.equals("6")) {
                                        System.out.println("Returning to the Dashboard...");
                                    } else {
                                        System.out.println("Error: Invalid selection, please enter an Integer from 1-5!" +
                                                "\nReturning to the Dashboard...\n");
                                    }
                                }
                            } else if (dashBoardSelection.equals("4")) {
                                System.out.println("Welcome to the stats page!" +
                                        "\nEnter 1 to View Stats:" +
                                        "\nEnter 2 to Sort Stats:" +
                                        "\nEnter 3 to Return to the Dashboard:");
                                String statsSelection = s.nextLine();
                                if (statsSelection.equals("1")) {
                                    MessageLog statsLog = new MessageLog();
                                    System.out.println(statsLog.getStats(currentUser));
                                } else if (statsSelection.equals("2")) {
                                    MessageLog statsLog = new MessageLog();
                                    System.out.println(statsLog.sortDashboard(currentUser));
                                } else if (statsSelection.equals("3")) {
                                    System.out.println("Returning to the Dashboard...");
                                } else {
                                    System.out.println("Error: Invalid Input! Please enter an Integer 1-2!" +
                                            "\nReturning to the Dashboard...\n");
                                }
                            } else if (dashBoardSelection.equals("5")) {
                                System.out.println("Welcome to the settings tab!" +
                                        "\nTo change your Email: 1" +
                                        "\nTo change your Password: 2" +
                                        "\nTo delete your account: 3" +
                                        "\nTo go back to the Dashboard: 4");
                                String settingsSelection = s.nextLine();
                                if (settingsSelection.equals("1")) {
                                    ArrayList<String> contentsOfCSV = new ArrayList<>();
                                    String newEmail = "";
                                    System.out.println("Please input your new Email:");
                                    newEmail = s.nextLine();
                                    boolean invalidEmail = false;
                                    boolean cleared = false;

                                    while (!invalidEmail) {
                                        if (cleared) {
                                            break;
                                        }
                                        try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                            try (BufferedReader ecr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                                String l;
                                                while ((l = ecr.readLine()) != null) {
                                                    String[] accountEmail = l.split(",");
                                                    if (accountEmail[0].equals(newEmail)) {
                                                        System.out.println("Error: Email already in use! Try logging into the existing data.Account!" +
                                                                "\nReturning to the Dashboard...\n");
                                                        invalidEmail = true;
                                                        break;
                                                    }
                                                }
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                            if (invalidEmail) {
                                                break;
                                            } else {
                                                cleared = true;
                                            }

                                            String next;
                                            while ((next = acr.readLine()) != null) {
                                                String[] accountInfo = next.split(",");
                                                for (int i = 0; i < accountInfo.length; i++) {
                                                    if (accountInfo[i].equals(currentUser.getEmail())) {
                                                        //File f = new File("data/Accounts.csv");
                                                        contentsOfCSV.add(newEmail);

                                                    } else {
                                                        contentsOfCSV.add(accountInfo[i]);
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }

                                        try (FileWriter pw = new FileWriter(new File("data/Accounts.csv"))) {
                                            for (int i = 0; i < contentsOfCSV.size(); i++) {
                                                if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                                                    pw.write(contentsOfCSV.get(i));
                                                    pw.write("\n");
                                                } else {
                                                    pw.write(contentsOfCSV.get(i) + ",");
                                                }
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                        System.out.println("Email Successfully changed to: " + newEmail +
                                                "\nPlease Log In again with the new Email!");
                                        loggedIn = false;
                                    }


                                } else if (settingsSelection.equals("2")) {


                                    ArrayList<String> contentsOfCSV = new ArrayList<>();
                                    String newPassword = "";
                                    try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                        String next;
                                        while ((next = acr.readLine()) != null) {
                                            String[] accountInfo = next.split(",");
                                            for (int i = 0; i < accountInfo.length; i++) {
                                                if (accountInfo[i].equals(currentUser.getPassword()) && accountInfo[0].equals(currentUser.getEmail())) {
                                                    System.out.println("Please input your new Password:");
                                                    newPassword = s.nextLine();
                                                    contentsOfCSV.add(newPassword);

                                                } else {
                                                    contentsOfCSV.add(accountInfo[i]);
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    try (FileWriter pw = new FileWriter(new File("data/Accounts.csv"))) {
                                        for (int i = 0; i < contentsOfCSV.size(); i++) {
                                            if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                                                pw.write(contentsOfCSV.get(i));
                                                pw.write("\n");
                                            } else {
                                                pw.write(contentsOfCSV.get(i) + ",");
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    System.out.println("Password Successfully changed to: " + newPassword + "!" +
                                            "\nPlease Log In again with the new Password!");
                                    loggedIn = false;


                                } else if (settingsSelection.equals("3")) {

                                    ArrayList<String> contentsOfCSV = new ArrayList<>();
                                    try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                                        String next;
                                        while ((next = acr.readLine()) != null) {
                                            String[] accountInfo = next.split(",");
                                            for (int i = 0; i < 4; i++) {
                                                if (!(accountInfo[0].equals(currentUser.getEmail()) &&
                                                        accountInfo[1].equals(currentUser.getPassword()) &&
                                                        accountInfo[2].equals(currentUser.getType()) &&
                                                        accountInfo[3].contains("-"))) {
                                                    contentsOfCSV.add(accountInfo[i]);
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    try (FileWriter pw = new FileWriter(new File("data/Accounts.csv"))) {
                                        for (int i = 0; i < contentsOfCSV.size(); i++) {
                                            if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                                                pw.write(contentsOfCSV.get(i));
                                                pw.write("\n");
                                            } else {
                                                pw.write(contentsOfCSV.get(i) + ",");
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    System.out.println("data.Account Successfully Deleted!" +
                                            "\nPlease Log In again with a new data.Account!");
                                    loggedIn = false;

                                } else if (settingsSelection.equals("4")) {
                                    System.out.println("\nReturning to the Dashboard...\n");
                                } else {
                                    System.out.println("Please enter an Integer from 1-3 to select one of the options!" +
                                            "\nReturning to the Dashboard...\n");
                                }
                            } else if (dashBoardSelection.equals("6")) {
                                System.out.println("logging out of your account...");
                                accountFound = true;
                                break;
                            } else {
                                System.out.println("Please enter an Integer from 1-3 to select one of the options!");
                            }
                        }
                    }
                }


                //Disconnecting

            } else if (account.equals("3")) {
                System.out.println("Thank you for using LinkedOut! Have a Great Day!");
                connected = false;


                //Invalid Input


            } else {
                System.out.println("Please enter an Integer from 1-6 to select one of the options!");
            }
        }
        s.close();
    }
}