import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.HashMap;

public class Customer extends Account {
    private ArrayList<String> stores;
    private ArrayList<String> words;
    private ArrayList<Integer> numMSG;
    private ArrayList<HashMap> maps;

    public Customer(String email, String pswd) {
        super(email, pswd, "Customer");
        stores = new ArrayList<>();
        words = new ArrayList<>();
        numMSG = new ArrayList<>();
        maps = new ArrayList<>();

    }

    public ArrayList<Integer> getnumMSG() {
        return numMSG;
    }
    public ArrayList<HashMap> getMaps() {
        return maps;
    }
    public void addMSG(int indexOfStore, int numMessage) {
        numMSG.set(indexOfStore, numMessage + 1);
    }
    public void addStore(String storeName){
        stores.add(storeName);
        numMSG.add(1);
    }

    public ArrayList<String> getStores() {
        return stores;
    }

    public ArrayList<String> getWords() {
        return words;
    }
}
