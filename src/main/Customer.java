import java.util.ArrayList;
import java.util.HashMap;

/**
 * This program creates a customer with the stores they have message and the number of messages they have sent to
 * each store as well as the number of occurences of each word they have sent
 * @author David panek
 * @version 11/13/23
 */
public class Customer extends Account {
    private ArrayList<String> stores;
    private ArrayList<Integer> numMSG;
    private ArrayList<HashMap> maps;

    public Customer(String email, String pswd) {
        super(email, pswd, "Customer");
        stores = new ArrayList<>();
        numMSG = new ArrayList<>();
        maps = new ArrayList<>();

    }
    public void addWord(int indexOfMap, String word){
        Integer occurrence = (Integer) maps.get(indexOfMap).get(word);
        maps.get(indexOfMap).replace(word,occurrence + (Integer)1);
    }
    public ArrayList<HashMap> getMaps() {
        return maps;
    }
    public void setMap(int index,HashMap<String,Integer> map){
        maps.set(index,map);

    }
    public ArrayList<Integer> getnumMSG() {
        return numMSG;
    }
    public void addMSG(int indexOfStore, int numMessage) {
        numMSG.set(indexOfStore, numMessage + 1);
    }
    public void addStore(String storeName){
        HashMap<String,Integer> map = new HashMap<>();
        maps.add(map);
        stores.add(storeName);
        numMSG.add(1);
    }

    public ArrayList<String> getStores() {
        return stores;
    }
}
