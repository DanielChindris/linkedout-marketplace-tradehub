import java.io.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MessageLog {
    //fields
    private ArrayList<Message> messages;
    private String store;
    private Customer customer; //Customers should have their own Message logs
    private Seller seller; //Customers should have their own Message logs

    //constructor
    public MessageLog(ArrayList<Message> messages, String store,
                      Customer customer, Seller seller) {
        this.messages = messages;
        this.store = store;
        this.customer = customer;
        this.seller = seller;
    }

    //methods
    public void printLog() {
        for (int i = 0; i < messages.size(); i++) {
            System.out.println(messages.get(i).toString());
            System.out.println();
        }
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }

    public void setMessages(ArrayList<Message> messages) {
        this.messages = messages;
    }

    public String getStore() {
        return store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Seller getSeller() {
        return seller;
    }

    public void setSeller(Seller seller) {
        this.seller = seller;
    }

    public void printMessages(Account sender, Account receiver) {
        try (BufferedReader reader = new BufferedReader(new FileReader("data" +
                "/MessageLog.csv"))) {
            String line;
            reader.readLine(); // Skip the first line containing the headers
            while ((line = reader.readLine()) != null) {
                String[] message = line.split(",");
                if ((message[0].equals(sender.getEmail()) && message[1].equals(receiver.getEmail()))) {
                    Instant instant =
                            Instant.ofEpochMilli(Long.parseLong(message[4]));
                    LocalDateTime localDateTime =
                            LocalDateTime.ofInstant(instant,
                                    ZoneId.systemDefault());
                    String formattedDateTime =
                            localDateTime.format(DateTimeFormatter.ofPattern(
                                    "yyyy-MM-dd HH:mm:ss"));
                    System.out.println(message[2] + " " + formattedDateTime);
                }
                if (message[1].equals(sender.getEmail()) && message[0].equals(receiver.getEmail())) {
                    Instant instant =
                            Instant.ofEpochMilli(Long.parseLong(message[4]));
                    LocalDateTime localDateTime =
                            LocalDateTime.ofInstant(instant,
                                    ZoneId.systemDefault());
                    String formattedDateTime =
                            localDateTime.format(DateTimeFormatter.ofPattern(
                                    "yyyy-MM-dd HH:mm:ss"));
                    System.out.println(message[3] + " " + formattedDateTime);
                }
            }
        } catch (IOException e) {
            e.printStackTrace(); // Print the stack trace if an error occurs
        }
    }

    public void sendMessage(String msg, Account sender, Account receiver){
        try{
            //BufferedReader br = new BufferedReader(new FileReader("data" +"/MessageLog.csv"));
            PrintWriter pw = new PrintWriter(new FileWriter("data" +"/MessageLog.csv",true));
            /*String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            while(line != null){
                line = br.readLine();
            }*/
            pw.println(sender.getEmail() + "," + receiver.getEmail() + "," + msg + "," + msg + "," + LocalDateTime.now());
            pw.flush();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    // for this I basically rewrite the csv without the deleted message for that person
    public void deleteMessage(String msg, Account sender, Account receiver){
        try{
            File old = new File("data" +"/MessageLog.csv");
            BufferedReader br = new BufferedReader(new FileReader(old));
            File temp = new File("temp.csv");
            PrintWriter pw = new PrintWriter(new FileWriter(temp));
            String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            while(line != null){
                String[] message = line.split(",");
                if(message[0].equalsIgnoreCase(sender.getEmail()) && message[1].equalsIgnoreCase(receiver.getEmail()) && message[2].equalsIgnoreCase(msg)){
                    pw.println(message[0] + "," + message[1] + "," + "" + "," + message[3] + "," + LocalDateTime.now());
                    pw.flush();
                } else {
                    pw.println(message[0] + "," + message[1] + "," + message[2] + "," + message[3] + "," + LocalDateTime.now());
                    pw.flush();
                }
                line = br.readLine();
            }
            old.delete();
            temp.renameTo(old);
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    public void editMessage(String oldMsg,String newMsg, Account sender, Account receiver){
        try{
            File old = new File("data" +"/MessageLog.csv");
            BufferedReader br = new BufferedReader(new FileReader(old));
            File temp = new File("temp.csv");
            PrintWriter pw = new PrintWriter(new FileWriter(temp));
            String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            while(line != null){
                String[] message = line.split(",");
                if(message[0].equalsIgnoreCase(sender.getEmail()) && message[1].equalsIgnoreCase(receiver.getEmail()) && message[2].equalsIgnoreCase(oldMsg)){
                    pw.println(message[0] + "," + message[1] + "," + newMsg + "," + newMsg + "," + LocalDateTime.now());
                    pw.flush();
                } else {
                    pw.println(message[0] + "," + message[1] + "," + message[2] + "," + message[3] + "," + LocalDateTime.now());
                    pw.flush();
                }
                line = br.readLine();
            }
            old.delete();
            temp.renameTo(old);
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}