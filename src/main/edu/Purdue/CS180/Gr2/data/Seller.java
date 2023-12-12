package edu.Purdue.CS180.Gr2.data;

import java.io.*;
import java.util.ArrayList;
import edu.Purdue.CS180.Gr2.MessageLog;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
public class Seller extends Account implements Serializable{

    private ArrayList<String> stores;


    public Seller(String email, String password) {
        super(email, password, "Seller");
        stores = new ArrayList<>();
    }

    public ArrayList<String> getStores() {
        return stores;
    }

    //rewriting the contents of Accounts.csv and  appending the given store to the current seller's line in the csv
    public void addStore(String storeName) {
        stores.add(storeName);
        try (BufferedReader br = new BufferedReader(new FileReader("data/Accounts.csv"))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
                String[] accountInfo = line.split(",");
                if (accountInfo[0].equals(getEmail()))
                    sb.append(storeName).append("; ");
                sb.append("\n");
            }
            PrintWriter pw = new PrintWriter(new FileWriter("data/Accounts.csv"), true);
            pw.print("");
            pw.append(sb.toString());
            pw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
