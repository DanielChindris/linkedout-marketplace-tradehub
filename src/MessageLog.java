import java.io.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MessageLog {
    //fields
    private static ArrayList<String> stores = new ArrayList<>();
    // num of messages each store has recieved
    private static ArrayList<Integer> numMSG = new ArrayList<>();
    private static ArrayList<Customer> customers = new ArrayList<>();
    private static ArrayList<Seller> sellers = new ArrayList<>();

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

    public void sendMessage(String msg, Customer sender, Seller receiver, String store) {
        // when the user selects a store to message just store that so this method can work, makes this a lot easier
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("data" + "/MessageLog.csv", true));
            pw.println(sender.getEmail() + "," + receiver.getEmail() + "," + msg + "," + msg + "," + LocalDateTime.now());
            pw.flush();
            // calculates the number of messages each store receives
            numMSG.set(stores.indexOf(store), numMSG.get(stores.indexOf(store)) + 1);

            // keeps track of the number of messages a customer has sent to each store
            if (!customers.get(customers.indexOf(sender)).getStores().contains(store)) {
                customers.get(customers.indexOf(sender)).addStore(store);
                //customers.get(customers.indexOf(sender)).getnumMSG().add(1);
            } else {
                int indexOfCustomer = customers.indexOf(sender);
                int indexOfStore = customers.get(indexOfCustomer).getStores().indexOf(store);
                int nummessage = customers.get(indexOfCustomer).getnumMSG().get(indexOfStore);
                // adds 1 to the num of messages this customer has sent to that store
                customers.get(indexOfCustomer).addMSG(indexOfStore,nummessage);
            }
            String[] word = msg.split(" ");

            for (int i = 0; i < word.length; i++) {
                ArrayList<HashMap> sellmap = receiver.getMaps();
                sellmap.get(receiver.getStores().indexOf(store)).replace(word[i],
                                    sellmap.get(receiver.getStores().indexOf(store)).get(word[i]));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void sendMessage(String msg, Seller sender, Customer receiver, String store) {
        // when the user selects a store to message just store that so this method can work, makes this a lot easier
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("data" + "/MessageLog.csv", true));
            pw.println(sender.getEmail() + "," + receiver.getEmail() + "," + msg + "," + msg + "," + LocalDateTime.now());
            pw.flush();
            // calculates the number of messages each store receives
            //numMSG.set(stores.indexOf(store), numMSG.get(stores.indexOf(store)) + 1);


            // does the assigning the number of messages each store has received from each customer
            /*if (sender.getType().equalsIgnoreCase("Customer")) {
                if (!customers.get(customers.indexOf(sender)).getStores().contains(store)) {
                    customers.get(customers.indexOf(sender)).getStores().add(store);
                    customers.get(customers.indexOf(sender)).getnumMSG().add(1);
                } else {
                    int indexOfCustomer =customers.indexOf(sender);
                    int indexOfStore = customers.get(indexOfCustomer).getStores().indexOf(store);
                    int message = customers.get(indexOfCustomer).getnumMSG().get(indexOfStore);
                    customers.get(indexOfCustomer).getnumMSG().set(indexOfStore,message +1 );
                }
            } else if (sender.getType().equalsIgnoreCase("Seller")) {
                if (!customers.get(customers.indexOf(sender)).getStores().contains(store)) {
                    customers.get(customers.indexOf(sender)).getStores().add(store);
                    customers.get(customers.indexOf(sender)).getnumMSG().add(1);
                } else {
                    int indexOfCustomer =customers.indexOf(sender);
                    int indexOfStore = customers.get(indexOfCustomer).getStores().indexOf(store);
                    int message = customers.get(indexOfCustomer).getnumMSG().get(indexOfStore);
                    customers.get(indexOfCustomer).getnumMSG().set(indexOfStore,message +1 );
                }
                // this is implemented for the send message where the customer is sending the message
                for (int i = 0; i < msg.length(); i++) {
                    int index = seller.getStores().get(seller.getStores().indexOf(store));
                }
            }*/
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // for this I basically rewrite the csv without the deleted message for that person
    public void deleteMessage(String msg, Account sender, Account receiver) {
        try {
            File old = new File("data" + "/MessageLog.csv");
            BufferedReader br = new BufferedReader(new FileReader(old));
            File temp = new File("temp.csv");
            PrintWriter pw = new PrintWriter(new    FileWriter(temp));
            String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            while (line != null) {
                String[] message = line.split(",");
                if (message[0].equalsIgnoreCase(sender.getEmail()) && message[1].equalsIgnoreCase(receiver.getEmail()) && message[2].equalsIgnoreCase(msg)) {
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void editMessage(String oldMsg, String newMsg, Account sender, Account receiver) {
        try {
            File old = new File("data" + "/MessageLog.csv");
            BufferedReader br = new BufferedReader(new FileReader(old));
            File temp = new File("temp.csv");
            PrintWriter pw = new PrintWriter(new FileWriter(temp));
            String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            while (line != null) {
                String[] message = line.split(",");
                if (message[0].equalsIgnoreCase(sender.getEmail()) && message[1].equalsIgnoreCase(receiver.getEmail()) && message[2].equalsIgnoreCase(oldMsg)) {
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void addStore(String store) {
        if (!stores.contains(store)) {
            stores.add(store);
        }
    }
    public String getStats(Customer cust){
        String str = "Messages each store has received\n";
        // list of stores by the # of messages they have received
        for (int i = 0; i < stores.size(); i++) {
            str += stores.get(i) + ": " + numMSG.get(i) + " messages\n";
        }
        str += "Stores you have messaged:\n";
        for (int i = 0; i < cust.getStores().size(); i++) {
            str += cust.getStores().get(i) + ": " + cust.getnumMSG().get(i) + " messages\n";

    public void updateMessages() {
        try (BufferedReader reader = new BufferedReader(new FileReader("data" +
                "/MessageLog.csv"))) {
            String line;
            reader.readLine(); // Skip the first line containing the headers
            this.messages = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                String[] message = line.split(",");
                messages.add(new Message(message[0], message[1],
                            message[2], message[3],
                            Long.parseLong(message[4]),
                            Boolean.parseBoolean(message[5])));

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void printMessages(Account user1, Account user2) {
        this.updateMessages();
        for (Message message: this.messages) {

            if (message.getSenderEmail().equals(user1.getEmail()) && message.getReceiverEmail().equals(user2.getEmail())) {
                Instant instant =
                        Instant.ofEpochMilli(message.getTimestamp());
                LocalDateTime localDateTime =
                        LocalDateTime.ofInstant(instant,
                                ZoneId.systemDefault());
                String formattedDateTime =
                        localDateTime.format(DateTimeFormatter.ofPattern(
                                "yyyy-MM-dd HH:mm:ss"));
                System.out.println(message.getSenderEmail() + " " + formattedDateTime
                        + " " + message.getSenderView());
            } else if (message.getReceiverEmail().equals(user1.getEmail()) && message.getSenderEmail().equals(user2.getEmail())) {
                Instant instant =
                        Instant.ofEpochMilli(message.getTimestamp());
                LocalDateTime localDateTime =
                        LocalDateTime.ofInstant(instant,
                                ZoneId.systemDefault());
                String formattedDateTime =
                        localDateTime.format(DateTimeFormatter.ofPattern(
                                "yyyy-MM-dd HH:mm:ss"));
                System.out.println(message.getSenderEmail() + " " + formattedDateTime
                        + " " + message.getReceiverView());
            }
        }
    }

    public String exportMessages(Account user1, Account user2) {
        this.updateMessages();
        String fileName =
                "output/" + user1.getEmail() + "-" + user2.getEmail() +
                ".csv";

        try (PrintWriter pw = new PrintWriter(new FileOutputStream(fileName))) {
            pw.println(user1.getEmail() + "," + user2.getEmail() + ",Message," +
                    "Time,Edited");

            for (Message message: this.messages) {
                if ((message.getSenderEmail().equals(user1.getEmail()) && message.getReceiverEmail().equals(user2.getEmail())) || (message.getReceiverEmail().equals(user1.getEmail()) && message.getSenderEmail().equals(user2.getEmail()))) {
                    pw.println(message.toCSVFormat(user1.getEmail()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return fileName;
    }

    public void sendMessage(String msg, Account sender, Account receiver, String store) {
        // when the user selects a store to message just store that so this method can work, makes this a lot easier
        try {
            //BufferedReader br = new BufferedReader(new FileReader("data" +"/MessageLog.csv"));
            PrintWriter pw = new PrintWriter(new FileWriter("data" + "/MessageLog.csv", true));
            /*String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            whi
              le(line != null){
                line = br.readLine();
            }*/
            pw.println(sender.getEmail() + "," + receiver.getEmail() + "," + msg + "," + msg + "," + LocalDateTime.now());
            pw.flush();
            // calculates the number of messages each store receives
            numMSG.set(stores.indexOf(store), numMSG.get(stores.indexOf(store)) + 1);
            if (sender.getType().equalsIgnoreCase("Customer")) {
                if (!customers.get(customers.indexOf(sender)).getStores().contains(store)) {
                    customers.get(customers.indexOf(sender)).getStores().add(store);
                    customers.get(customers.indexOf(sender)).getnumMSG().add(1);
                } else {
                    int indexOfCustomer =customers.indexOf(sender);
                    int indexOfStore = customers.get(indexOfCustomer).getStores().indexOf(store);
                    int message = customers.get(indexOfCustomer).getnumMSG().get(indexOfStore);
                    customers.get(indexOfCustomer).getnumMSG().set(indexOfStore,message +1 );
                }
            } else if (sender.getType().equalsIgnoreCase("Seller")) {
                if (!customers.get(customers.indexOf(sender)).getStores().contains(store)) {
                    customers.get(customers.indexOf(sender)).getStores().add(store);
                    customers.get(customers.indexOf(sender)).getnumMSG().add(1);
                } else {
                    int indexOfCustomer =customers.indexOf(sender);
                    int indexOfStore = customers.get(indexOfCustomer).getStores().indexOf(store);
                    int message = customers.get(indexOfCustomer).getnumMSG().get(indexOfStore);
                    customers.get(indexOfCustomer).getnumMSG().set(indexOfStore,message +1 );
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // for this I basically rewrite the csv without the deleted message for that person
    public void deleteMessage(String msg, Account sender, Account receiver) {
        try {
            File old = new File("data" + "/MessageLog.csv");
            BufferedReader br = new BufferedReader(new FileReader(old));
            File temp = new File("temp.csv");
            PrintWriter pw = new PrintWriter(new FileWriter(temp));
            String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            while (line != null) {
                String[] message = line.split(",");
                if (message[0].equalsIgnoreCase(sender.getEmail()) && message[1].equalsIgnoreCase(receiver.getEmail()) && message[2].equalsIgnoreCase(msg)) {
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void editMessage(String oldMsg, String newMsg, Account sender, Account receiver) {
        try {
            File old = new File("data" + "/MessageLog.csv");
            BufferedReader br = new BufferedReader(new FileReader(old));
            File temp = new File("temp.csv");
            PrintWriter pw = new PrintWriter(new FileWriter(temp));
            String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            while (line != null) {
                String[] message = line.split(",");
                if (message[0].equalsIgnoreCase(sender.getEmail()) && message[1].equalsIgnoreCase(receiver.getEmail()) && message[2].equalsIgnoreCase(oldMsg)) {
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void addStore(String store) {
        if (!stores.contains(store)) {
            stores.add(store);
        }
    }
    public void getStats(Customer cust){
        String str = "Messages each store has received\n";
        // list of stores by the # of messages they have recieved
        for (int i = 0; i < stores.size(); i++) {
            str += stores.get(i) + ": " + numMSG.get(i) + " messages\n";
        }
        str += "Stores you have messaged:\n";
        for (int i = 0; i < cust.getStores().size(); i++) {
            str += cust.getStores().get(i) + ": " + cust.getnumMSG().get(i) + " messages\n";

        }
        System.out.println(str);
    }
}
        }
        return str;
    }
    public void getStats(Seller sell){
        String str = "Messages each store has received from each customer\n";
        // list of stores by the # of messages they have recieved
        for (int i = 0; i < seller.getStores().size(); i++) {
            str += seller.getStores().get(i) + ":\n";
            String store = seller.getStores().get(i);
            for (int j = 0; j < customers.size(); j++) {
                if(customers.get(j).getStores().contains(seller.getStores().get(i))){
                    str += customers.get(j).getEmail() + " sent " +
                    customers.get(j).getnumMSG().get(customers.get(j).getStores().indexOf(store)) + " messages";
                }
            }
        }
        System.out.println(str);
    }
}