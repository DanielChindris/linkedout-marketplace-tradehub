import java.io.*;
import java.util.ArrayList;

public class Seller extends Account{

    private ArrayList<String> stores;


    public Seller(String email, String password) {
        super(email, password, "Seller");
        stores = new ArrayList<>();
    }
    public ArrayList<String> getStores() {
        return stores;
    }
    //didn't include setStore because didn't seem necessary

    //rewriting the contents of Accounts.csv and  appending the given store to the current seller's line in the csv
    public void addStore(String storeName) {
        stores.add(storeName);
        MessageLog.addStore(storeName);
        try (BufferedReader br = new BufferedReader(new FileReader("Accounts.csv"))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
                if (line.startsWith(getEmail()))
                    sb.append(storeName + " ");
                sb.append("\n");
            }
            PrintWriter pw = new PrintWriter(new FileWriter("Accounts.csv"), true);
            pw.print("");
            pw.append(sb.toString());
            pw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
