package edu.Purdue.CS180.Gr2;

import edu.Purdue.CS180.Gr2.data.Account;
import edu.Purdue.CS180.Gr2.data.Customer;
import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.data.Seller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
public class AccountsManager {

    private static AccountsManager instance;

    private AccountsManager() {

    }

    public static synchronized AccountsManager getInstance() {
        if (instance == null)
            instance = new AccountsManager();
        return instance;
    }

    public synchronized String verifyEmail(RequestData requestData) {
        try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                "/Accounts.csv"))) {
            if (requestData.getEmail().contains(" ") || requestData.getEmail().contains(",")) {
                return "Error: Spaces and/or commas are not permitted for " +
                        "email creation";
            } else {
                String line;
                boolean invalidEmail = false;
                while ((line = acr.readLine()) != null) {
                    String[] accountEmail = line.split(",");
                    if (accountEmail[0].equals(requestData.getEmail())) {
                        return "Error: Email already in use!";
                    }
                }
                return "Success: Valid Email";
            }
        } catch (Exception e) {
            
        }
        return "Error: Failure in Verification";
    }

    public synchronized String createNewAccount(RequestData requestData) {
        if (requestData.getType().equals("Customer")) {
            Account newCustomer = new Customer(requestData.getEmail(),
                    requestData.getPassword());
            newCustomer.storeAccountDetails();
            return "Success: New Customer Account successfully created";
        } else if (requestData.getType().equals("Seller")) {
            Account newSeller = new Seller(requestData.getEmail(),
                    requestData.getPassword());
            newSeller.storeAccountDetails();
            return "Success: New Seller Account successfully created";
        } else {
            return "Error: Account Creation failed";
        }
    }

    public synchronized String logIn(RequestData requestData) {
        try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                "/Accounts.csv"))) {
            boolean emailNotFound = true;
            String userType = "";
            String line;
            while ((line = acr.readLine()) != null) {
                String[] accountElements = line.split(",");
                if (accountElements[0].equals(requestData.getEmail())) {
                    if (requestData.getPassword().equals(accountElements[1])) {
                        if (accountElements[2].equals("Customer")) {
                            if (requestData.getType().equalsIgnoreCase(
                                    "Customer")) {
                                userType = "Customer";
                            } else {
                                return "Error: Account Type Mismatch";
                            }
                        } else if (accountElements[2].equals("Seller")) {
                            if (requestData.getType().equalsIgnoreCase(
                                    "Seller")) {
                                userType = "Seller";
                            } else {
                                return "Error: Account Type Mismatch";
                            }
                        }
                        System.out.println("Welcome \"" + accountElements[0] + "\"!");
                        return "Success: " + userType + " Account Logged In";
                    } else {
                        return "Error: Incorrect Password";
                    }
                }
            }
            return "Error: Email Not Found";
        } catch (Exception e) {
            
        }
        return "Error: LogIn Failed";
    }

    public synchronized String changeEmail(RequestData requestData) {
        ArrayList<String> contentsOfCSV = new ArrayList<>();
        boolean invalidEmail = false;
        try {
            try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                    "/Accounts.csv"))) {
                try (BufferedReader ecr = new BufferedReader(new FileReader(
                        "data/Accounts.csv"))) {
                    String l;
                    while ((l = ecr.readLine()) != null) {
                        String[] accountEmail = l.split(",");
                        if (accountEmail[0].equals(requestData.getNewEmail())) {
                            return "Error: Email already in use";
                        }
                    }
                } catch (Exception e) {
                    
                }
                String next;
                while ((next = acr.readLine()) != null) {
                    String[] accountInfo = next.split(",");
                    for (int i = 0; i < accountInfo.length; i++) {
                        if (accountInfo[i].equals(requestData.getEmail())) {
                            //File f = new File("Accounts.csv");
                            contentsOfCSV.add(requestData.getNewEmail());

                        } else {
                            contentsOfCSV.add(accountInfo[i]);
                        }
                    }
                }

            } catch (Exception e) {
                
            }

            try (FileWriter pw =
                         new FileWriter(new File("data/Accounts.csv"))) {
                for (int i = 0; i < contentsOfCSV.size(); i++) {
                    if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                        pw.write(contentsOfCSV.get(i));
                        pw.write("\n");
                    } else {
                        pw.write(contentsOfCSV.get(i) + ",");
                    }
                }
            } catch (Exception e) {
                
            }
            if (!invalidEmail)
                return "Success: Email Successfully changed";
        } catch (Exception e) {
            
        }
        return "Error: Email changed unsuccessfully";
    }

    public synchronized String changePassword(RequestData requestData) {
        try {
            ArrayList<String> contentsOfCSV = new ArrayList<>();
            try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                    "/Accounts.csv"))) {
                String next;
                while ((next = acr.readLine()) != null) {
                    String[] accountInfo = next.split(",");
                    for (int i = 0; i < accountInfo.length; i++) {
                        if (accountInfo[i].equals(requestData.getPassword()) && accountInfo[0].equals(requestData.getEmail())) {
                            contentsOfCSV.add(requestData.getNewPassword());
                        } else {
                            contentsOfCSV.add(accountInfo[i]);
                        }
                    }
                }
            } catch (Exception e) {
                
            }

            try (FileWriter pw =
                         new FileWriter(new File("data/Accounts.csv"))) {
                for (int i = 0; i < contentsOfCSV.size(); i++) {
                    if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                        pw.write(contentsOfCSV.get(i));
                        pw.write("\n");
                    } else {
                        pw.write(contentsOfCSV.get(i) + ",");
                    }
                }
            } catch (Exception e) {
                
            }
            return "Success: Password Successfully changed";
        } catch (Exception e) {
            
        }
        return "Error: Password changed unsuccessfully";
    }

    public synchronized String deleteAccount(RequestData requestData) {
        try {
            ArrayList<String> contentsOfCSV = new ArrayList<>();
            try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                    "/Accounts.csv"))) {
                String next;
                while ((next = acr.readLine()) != null) {
                    String[] accountInfo = next.split(",");
                    for (int i = 0; i < 4; i++) {
                        if (!(accountInfo[0].equals(requestData.getEmail()) &&
                                accountInfo[1].equals(requestData.getPassword()) &&
                                accountInfo[2].equals(requestData.getType()) &&
                                accountInfo[3].contains("-"))) {
                            contentsOfCSV.add(accountInfo[i]);
                        }
                    }
                }
            } catch (Exception e) {
                
            }

            try (FileWriter pw =
                         new FileWriter(new File("data/Accounts.csv"))) {
                for (int i = 0; i < contentsOfCSV.size(); i++) {
                    if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                        pw.write(contentsOfCSV.get(i));
                        pw.write("\n");
                    } else {
                        pw.write(contentsOfCSV.get(i) + ",");
                    }
                }
            } catch (Exception e) {
                
            }
            return "Success: Account Successfully Deleted";
        } catch (Exception e) {
            
        }
        return "Error: Account deletion Unsuccessful";
    }

    public synchronized ArrayList<String> getStores() {
        ArrayList<String> allCurrentStores = new ArrayList<>();
//        String storeSellerEmail = "";
//        String storeSellerPassword = "";
//        boolean noStores = true;
        try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                "/Accounts.csv"))) {
            String next;
            while ((next = acr.readLine()) != null) {
                String[] sellerInfo = next.split(",");
                if (sellerInfo[2].equals("Seller")) {
//                    noStores = false;
                    if (!sellerInfo[3].equals("-")) {
                        String[] everyStore = sellerInfo[3].split(";");
                        for (int i = 0; i < everyStore.length; i++) {
                            if (!everyStore[i].equals(" ")) {
//                                System.out.println(everyStore[i].substring
//                                (1));
                                allCurrentStores.add(everyStore[i].substring(1));
                            }
                        }
                    }
//                    else {
//                        System.out.println("No Stores for \"" + 
//                        sellerInfo[0] + "\" yet!");
//                    }
                }
            }
            return allCurrentStores;
        } catch (Exception e) {
            
        }
        return new ArrayList<>();
    }

    public synchronized String getSellerFromStore(RequestData requestData) {
        try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                "/Accounts.csv"))) {
            String storeSellerEmail;
            String storeSellerPassword;
            String next;
            while ((next = acr.readLine()) != null) {
                String[] sellerInfo = next.split(",");
                if (sellerInfo[3].contains(requestData.getStore())) {
                    storeSellerEmail = sellerInfo[0];
//                    storeSellerPassword = sellerInfo[1];
                    return storeSellerEmail;
                }
            }
        } catch (Exception e) {
            
        }
        return null;
    }

    public synchronized String addStore(RequestData requestData) {
        requestData.getSeller().addStore(requestData.getStore());
        return "Success: Added " + requestData.getStore() + " Store to " + requestData.getSeller().getEmail()
                + "'s stores";
    }

    public synchronized ArrayList<String> getCustomers() {
        ArrayList<String> allCurrentCustomers = new ArrayList<>();
        String customerEmail = "";
        String customerPassword = "";
        boolean noCustomers = true;

//        System.out.println("Here are all of the Customers in the 
//        Marketplace:");
        try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                "/Accounts.csv"))) {
            String next;
            while ((next = acr.readLine()) != null) {
                String[] sellerInfo = next.split(",");
                if (sellerInfo[2].equals("Customer")) {
//                    
                    allCurrentCustomers.add(sellerInfo[0]);
                }
            }
            return allCurrentCustomers;
        } catch (Exception e) {
            
        }
        return new ArrayList<>();
    }

    public synchronized String searchForAccount(RequestData requestData) {
        try (BufferedReader acr = new BufferedReader(new FileReader("data" +
                "/Accounts.csv"))) {
            String line;
//            boolean invalidEmail = false;
            while ((line = acr.readLine()) != null) {
                String[] accountEmail = line.split(",");
                if (accountEmail[0].equals(requestData.getEmail()) && accountEmail[2].equals(requestData.getType())) {
                    return "Success: Valid Recipient";
                }
            }
            return "Error: Cannot message Account given";
        } catch (Exception e) {
            
        }
        return "Error: Failure in Search";
    }


}
