import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;

public class Customer {
    private ArrayList<String> stores;
    private ArrayList<String> messages;
    private String name;
    private String usn;
    private String pswd;
    public Customer (String name, String usn, String pswd){
        this.name = name;
        this.usn = usn;
        this.pswd = pswd;
    }

    public String getUsn() {
        return usn;
    }

    public String getPswd() {
        return pswd;
    }
    // only need if we want the option to change log in info
    public void setUsn(String usn) {
        this.usn = usn;
    }
    // only need if we want the option to change log in info
    public void setPswd(String pswd) {
        this.pswd = pswd;
    }
    public void sendMessage(String message, String receipt){
        try{
            BufferedReader br = new BufferedReader(new FileReader(receipt+".csv"));
            PrintWriter pw  = new PrintWriter(new FileWriter(receipt+".csv", true));
            String line = br.readLine();
            while(line != null && !line.startsWith("-----"+receipt)){
                line = br.readLine();
            }
            pw.println(message);
            pw.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void deleteMessage(String message, String receipt){

    }
    public void editMessage(String message, String receipt){

    }
}
