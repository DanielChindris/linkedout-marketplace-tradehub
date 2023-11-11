import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;

public class Customer extends Account{
    private ArrayList<String> stores;
    private ArrayList<String> words;
    public Customer (String email, String pswd){
        super(email,pswd,"Customer");
    }
}
