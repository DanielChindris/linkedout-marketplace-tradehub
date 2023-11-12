import java.util.ArrayList;
import java.util.HashMap;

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
        Integer occurance = (Integer) maps.get(indexOfMap).get(word);
        maps.get(indexOfMap).replace(word,occurance + (Integer)1);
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
        HashMap<String,Integer> map = new HashMap<String,Integer>();
        maps.add(map);
        stores.add(storeName);
        numMSG.add(1);
    }

    public ArrayList<String> getStores() {
        return stores;
    }
}
