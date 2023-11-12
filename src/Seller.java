import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Seller extends Account{

    private ArrayList<String> stores;
    private ArrayList<HashMap> maps;
    //private static  Map<String,Integer>  numWords = new HashMap<String,Integer>();
    //private Map<String, Integer> map = new HashMap<String, Integer>();


    public Seller(String email, String password) {
        super(email, password, "Seller");
        stores = new ArrayList<>();
        maps = new ArrayList<>();
    }
    public ArrayList<HashMap> getMaps() {
        return maps;
    }
    public void addWord(int index, String word, int indexOfMap){
        HashMap<String,Integer> tempMap = maps.get(indexOfMap);
        if(tempMap.containsKey(word)){
        }
    }
    public ArrayList<String> getStores() {
        return stores;
    }
    //didn't include setStore because didn't seem necessary

    //rewriting the contents of Accounts.csv and  appending the given store to the current seller's line in the csv
    public void addStore(String storeName) {
        stores.add(storeName);
        MessageLog.addStore(storeName);
        maps.add(new HashMap<String,Integer>());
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
