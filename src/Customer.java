import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;

public class Customer extends Account{
    private ArrayList<String> stores;
    private ArrayList<String> words;
    private ArrayList<Integer> numMSG;
    public Customer (String email, String pswd){
        super(email,pswd,"Customer");
        stores = new ArrayList<>();
        words = new ArrayList<>();
        numMSG = new ArrayList<>();
    }
    public ArrayList<Integer> getnumMSG(){
        return numMSG;
    }
    public ArrayList<String> getStores(){
        return stores;
    }
}
