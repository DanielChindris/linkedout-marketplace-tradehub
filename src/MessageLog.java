import java.io.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class MessageLog {
    //fields
    // each store that has ever been created
    private static ArrayList<String> stores = new ArrayList<>();
    // num of messages each store has recieved, keeps track of the number of
    // messages each store has recieved for the
    // stats page
    private static ArrayList<Integer> numMSG = new ArrayList<>();
    // every customer that has ever been created
    // used to hold every store a customer has message,how many times that
    // customer has messaged the store and the
    // most common words in the messages
    private static ArrayList<Customer> customers = new ArrayList<>();
    // every seller that has ever been created
    private static ArrayList<Seller> sellers = new ArrayList<>();

    private static ArrayList<Message> messages;

    //constructor
    public MessageLog(ArrayList<Message> messages) {
        this.messages = messages;
    }

    public MessageLog() {
        this.messages = new ArrayList<>();
        this.updateMessages();
    }

    public static void addStore(String store) {
        // used to add a store to stores arraylist when a new one is created
        if (!stores.contains(store)) {
            stores.add(store);
        }
    }

    public static void addSeller(Seller seller) {
        // used to add a store to stores arraylist when a new one is created
        if (!sellers.contains(seller)) {
            sellers.add(seller);
        }
    }

    public static void addCustomer(Customer customer) {
        // used to add a store to stores arraylist when a new one is created
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }

    public void setMessages(ArrayList<Message> messages) {
        this.messages = messages;
    }

    public void sendMessage(String msg, Customer sender, Seller receiver,
                            String store) {
        // when the user selects a store to message just store that so this
        // method can work, makes this a lot easier
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("data" +
                    "/MessageLog.csv", true));
            pw.println(sender.getEmail() + "," + receiver.getEmail() + "," + msg + "," + msg + "," + Instant.now().getEpochSecond() + ",false");
            pw.flush();
            if (!sellers.contains(receiver)) {
                sellers.add(receiver);
            }
            if (!customers.contains(sender)) {
                customers.add(sender);
            }
            // calculates the number of messages each store receives
            numMSG.set(stores.indexOf(store),
                    numMSG.get(stores.indexOf(store)) + 1);

            // keeps track of the number of messages a customer has sent to
            // each store
            if (!customers.get(customers.indexOf(sender)).getStores().contains(store)) {
                // if there the customer has no message this store before
                customers.get(customers.indexOf(sender)).addStore(store);
                //customers.get(customers.indexOf(sender)).getnumMSG().add(1);
            } else {
                // if the customer has already messaged this store add 1 to
                // the Num times they message this store in
                // their private field in their class/object
                int indexOfCustomer = customers.indexOf(sender);
                int indexOfStore =
                        customers.get(indexOfCustomer).getStores().indexOf(store);
                int nummessage =
                        customers.get(indexOfCustomer).getnumMSG().get(indexOfStore);
                // adds 1 to the num of messages this customer has sent to
                // that store
                customers.get(indexOfCustomer).addMSG(indexOfStore, nummessage);
            }
            String[] word = msg.split(" ");
            // goes through each word in message
            for (int i = 0; i < word.length; i++) {
                int indexOfStore = sender.getStores().indexOf(store);
                // adds 1 to the number of occurances to the map for each word
                //index of store is equal to the index of map in the customer
                // class
                sender.addWord(indexOfStore, word[i]);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // sendMessage method for when a Customer directly messages a Seller rather than through a store
    public void sendMessage(String msg, Customer sender, Seller receiver) {
        // when the user selects a store to message just store that so this
        // method can work, makes this a lot easier
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("data" +
                    "/MessageLog.csv", true));
            pw.println(sender.getEmail() + "," + receiver.getEmail() + "," + msg + "," + msg + "," + Instant.now().getEpochSecond() + ",false");
            pw.flush();
            if (!sellers.contains(receiver)) {
                sellers.add(receiver);
            }
            if (!customers.contains(sender)) {
                customers.add(sender);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendMessage(String msg, Seller sender, Customer receiver) {
        // when the user selects a store to message just store that so this
        // method can work, makes this a lot easier
        if (!sellers.contains(sender)) {
            sellers.add(sender);
        }
        if (!customers.contains(receiver)) {
            customers.add(receiver);
        }
        try {
            // adds the message to the end of the csv
            PrintWriter pw = new PrintWriter(new FileWriter("data" +
                    "/MessageLog.csv", true));
            pw.println(sender.getEmail() + "," + receiver.getEmail() + "," + msg + "," + msg + "," + Instant.now().getEpochSecond() + ",false");
            pw.flush();
            // calculates the number of messages each store receives
            //numMSG.set(stores.indexOf(store), numMSG.get(stores.indexOf
            // (store)) + 1);


            // does the assigning the number of messages each store has
            // received from each customer
            /*if (sender.getType().equalsIgnoreCase("Customer")) {
                if (!customers.get(customers.indexOf(sender)).getStores()
                .contains(store)) {
                    customers.get(customers.indexOf(sender)).getStores().add
                    (store);
                    customers.get(customers.indexOf(sender)).getnumMSG().add(1);
                } else {
                    int indexOfCustomer =customers.indexOf(sender);
                    int indexOfStore = customers.get(indexOfCustomer)
                    .getStores().indexOf(store);
                    int message = customers.get(indexOfCustomer).getnumMSG()
                    .get(indexOfStore);
                    customers.get(indexOfCustomer).getnumMSG().set
                    (indexOfStore,message +1 );
                }
            } else if (sender.getType().equalsIgnoreCase("Seller")) {
                if (!customers.get(customers.indexOf(sender)).getStores()
                .contains(store)) {
                    customers.get(customers.indexOf(sender)).getStores().add
                    (store);
                    customers.get(customers.indexOf(sender)).getnumMSG().add(1);
                } else {
                    int indexOfCustomer =customers.indexOf(sender);
                    int indexOfStore = customers.get(indexOfCustomer)
                    .getStores().indexOf(store);
                    int message = customers.get(indexOfCustomer).getnumMSG()
                    .get(indexOfStore);
                    customers.get(indexOfCustomer).getnumMSG().set
                    (indexOfStore,message +1 );
                }
                // this is implemented for the send message where the
                customer is sending the message
                for (int i = 0; i < msg.length(); i++) {
                    int index = seller.getStores().get(seller.getStores()
                    .indexOf(store));
                }
            }*/
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // for this I basically rewrite the csv without the deleted message for
    // that person
    public String deleteMessage(String msg, String senderEmail,
                              String receiverEmail) {
        try {
            //creates temp file to write csv to and just ignores/ excludes
            // message to be deleted
            // renames the temp file to the correct/old file name and deletes
            // the old one
            File old = new File("data" + "/MessageLog.csv");
            BufferedReader br = new BufferedReader(new FileReader(old));
            File temp = new File("temp.csv");
            PrintWriter pw = new PrintWriter(new FileWriter(temp));
            String line = br.readLine(); //ignores the first line oof labels
            line = br.readLine();
            boolean found = false;
            while (line != null) {
                String[] message = line.split(",");
                if (message[0].equalsIgnoreCase(senderEmail) && message[1].equalsIgnoreCase(receiverEmail) && message[2].equalsIgnoreCase(msg)) {
                    pw.println(message[0] + "," + message[1] + "," + "" + "," + message[3] + "," + LocalDateTime.now());
                    found = true;
                    pw.flush();
                } else {
                    pw.println(message[0] + "," + message[1] + "," + message[2] + "," + message[3] + "," + LocalDateTime.now());
                    pw.flush();
                }
                line = br.readLine();
            }
            old.delete();
            temp.renameTo(old);
            if (found)
                return "Edit was Successful!";
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "Message not Found! No edits were made!";
    }

    public String editMessage(String oldMsg, String newMsg, String user1email,
                            String user2email) {
        String result = "Message not Found! No edits were made!";
        try (BufferedReader br = new BufferedReader(new FileReader("data" +
                "/MessageLog.csv"))) {
            try (PrintWriter pw = new PrintWriter(new FileWriter("temp/temp" +
                    ".csv"))) {
                //creates temp file to write csv to and replaces the message you
                // want to change with the new one
                // renames the temp file to the correct/old file name and
                // deletes
                // the old one

                pw.println("Sender,Receiver,SenderView,ReceiverView,Time," +
                        "Edited");

                // Skip the first line containing the headers
                String line = br.readLine();
                boolean found = false;
                line = br.readLine();
                while (line != null) {
                    String[] message = line.split(",");
                    if (message[0].equalsIgnoreCase(user1email) && message[1].equalsIgnoreCase(user2email) && message[2].equalsIgnoreCase(oldMsg)) {
                        pw.println(message[0] + "," + message[1] + "," + newMsg + "," + newMsg + "," + Instant.now().getEpochSecond() + ",true");
                        found = true;
                        pw.flush();
                    } else {
                        pw.println(line);
                        pw.flush();
                    }
                    line = br.readLine();
                }
                if (found)
                    result = "Edit was Successful!";
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileInputStream fis = new FileInputStream("temp/temp.csv")) {
            try (FileOutputStream fos = new FileOutputStream("data" +
                    "/MessageLog.csv")) {

                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    fos.write(buffer, 0, bytesRead);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }

    public void updateMessages() {
        try (BufferedReader reader =
                     new BufferedReader(new FileReader("data" + "/MessageLog" + ".csv"))) {
            String line;
            reader.readLine(); // Skip the first line containing the headers
            this.messages = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                String[] message = line.split(",");
                messages.add(new Message(message[0], message[1], message[2],
                        message[3], Long.parseLong(message[4]),
                        Boolean.parseBoolean(message[5])));

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void printMessages(String user1email, String user2email) {
        this.updateMessages();
        for (Message message : this.messages) {

            if (message.getSenderEmail().equals(user1email) && message.getReceiverEmail().equals(user2email)) {
                if (message.getSenderView().isEmpty()) {
                    continue;
                }

                Instant instant = Instant.ofEpochSecond(message.getTimestamp());
                LocalDateTime localDateTime = LocalDateTime.ofInstant(instant
                        , ZoneId.systemDefault());
                String formattedDateTime =
                        localDateTime.format(DateTimeFormatter.ofPattern(
                                "yyyy-MM-dd HH:mm:ss"));
                System.out.println(message.getSenderEmail() + " " + formattedDateTime + " " + message.getSenderView());
            } else if (message.getReceiverEmail().equals(user1email) && message.getSenderEmail().equals(user2email)) {
                if (message.getReceiverView().isEmpty()) {
                    continue;
                }

                Instant instant = Instant.ofEpochSecond(message.getTimestamp());
                LocalDateTime localDateTime = LocalDateTime.ofInstant(instant
                        , ZoneId.systemDefault());
                String formattedDateTime =
                        localDateTime.format(DateTimeFormatter.ofPattern(
                                "yyyy-MM-dd HH:mm:ss"));
                System.out.println(message.getSenderEmail() + " " + formattedDateTime + " " + message.getReceiverView());
            }
        }
    }

    public boolean importMessages(String fileName) {
        if (!(new File(fileName).isFile())) {
            return false;
        }

        String patternString =
                "(\\S+) (\\d{4}-\\d{2}-\\d{2} " + "\\d{2}:\\d" + "{2}:\\d{2})" +
                        " (.*)";
        Pattern pattern = Pattern.compile(patternString);

        Set<String> uniqueEmails;

        // Check if there are only two unique emails in the file
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {
            String entireFile = reader.lines().collect(Collectors.joining("\n"
            ));

            Matcher matcher = pattern.matcher(entireFile);

            uniqueEmails = new HashSet<>();

            while (matcher.find()) {
                uniqueEmails.add(matcher.group(1));
            }

            if (uniqueEmails.size() != 2) {
                return false;
            }
        } catch (Exception e) {
            return false;
        }

        String user1Email = uniqueEmails.toArray()[0].toString();
        String user2Email = uniqueEmails.toArray()[1].toString();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {
            try (PrintWriter pw = new PrintWriter(new FileWriter("data" +
                    "/MessageLog.csv", true))) {
                String line;

                while ((line = reader.readLine()) != null) {
                    Matcher matcher = pattern.matcher(line);

                    String email = matcher.group(1);
                    String time = matcher.group(2);
                    String message = matcher.group(3);

                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                    LocalDateTime dateTime = LocalDateTime.parse(time,
                            formatter);
                    Instant instant =
                            dateTime.atZone(ZoneId.systemDefault()).toInstant();


                    if (email.equals(user1Email)) {
                        pw.println(user1Email + "," + user2Email + "," + message + "," + message + "," + instant.getEpochSecond() + "," + "false");
                    } else if (email.equals(user2Email)) {
                        pw.println(user2Email + "," + user1Email + "," + message + "," + message + "," + instant.getEpochSecond() + "," + "false");
                    }
                }
            }
        } catch (Exception e) {
            return false;
        }

        this.updateMessages();
        return true;
    }

    public String exportMessages(String user1email, String user2email) {
        this.updateMessages();
        String fileName =
                "output/" + user1email.split("@")[0] + "-" + user2email.split("@")[0] + ".csv";

        try (PrintWriter pw = new PrintWriter(new FileOutputStream(fileName))) {
            pw.println(user1email + "," + user2email + ",Message," + "Time," +
                    "Edited");

            for (Message message : this.messages) {
                if ((message.getSenderEmail().equals(user1email) && message.getReceiverEmail().equals(user2email)) || (message.getReceiverEmail().equals(user1email) && message.getSenderEmail().equals(user2email))) {
                    pw.println(message.toCSVFormat(user1email));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return fileName;
    }

    public String getStats(Seller seller) {
        int max1 = -1;
        String str1 = "";
        int max2 = -1;
        String str2 = "";
        int max3 = -1;
        String str3 = "";
        int max4 = -1;
        String str4 = "";
        int max5 = -1;
        String str5 = "";
        String str = "Messages each store has received from each customer:\n";
        // list of stores by the # of messages they have received
        for (int i = 0; i < seller.getStores().size(); i++) {
            // prints name of each of the seller's stores one at a time
            str += seller.getStores().get(i) + ":\n";
            String store = seller.getStores().get(i);
            for (int j = 0; j < customers.size(); j++) {
                // goes through each customer checking if they hav message a
                // store in this seller and if so prints
                if (customers.get(j).getStores().contains(seller.getStores().get(i))) {
                    // customers.get(j) is a customer with a store that the
                    // seller has
                    int indexOfMap =
                            customers.get(j).getStores().indexOf(store);
                    str += customers.get(j).getEmail() + " sent " +
                            customers.get(j).getnumMSG().get(customers.get(j).getStores().indexOf(store)) + " messages";
                    // number of messages sent to that store and the 5 most
                    // common words
                    str += " the 5 most common words are:\n";
                    //using this for convenience
                    HashMap<String, Integer> tempMap =
                            customers.get(j).getMaps().get(indexOfMap);
                    ArrayList<Integer> values =
                            (ArrayList<Integer>) tempMap.values();
                    String[] keys =
                            (String[]) customers.get(j).getMaps().get(indexOfMap).keySet().toArray();
                    for (int k = 0; k < keys.length; k++) {
                        if (values.get(k) > max1) {
                            max1 = values.get(k);
                            str1 = keys[k];
                        } else if (values.get(k) > max2) {
                            max2 = values.get(k);
                            str2 = keys[k];
                        } else if (values.get(k) > max3) {
                            max3 = values.get(k);
                            str3 = keys[k];
                        } else if (values.get(k) > max4) {
                            max4 = values.get(k);
                            str4 = keys[k];
                        } else if (values.get(k) > max5) {
                            max5 = values.get(k);
                            str5 = keys[k];
                        }
                    }
                }
            }
            str += str1 + ", " + str2 + "," + str3 + "," + str4 + "," + str5;
        }
        return str;
    }

    public String sortDashboard(Seller seller) {
        String most_common_words = "";
        ArrayList<String> common_words = new ArrayList<>();
        ArrayList<String> sorted_customers = new ArrayList<String>();
        ArrayList<Integer> sorted_nums = new ArrayList<Integer>();

        //printing of sorted dashboard
        //creating max occurrence variables ->
        int max1 = -1;
        String str1 = "";
        int max2 = -1;
        String str2 = "";
        int max3 = -1;
        String str3 = "";
        int max4 = -1;
        String str4 = "";
        int max5 = -1;
        String str5 = "";
        String str = "Messages each store has received from each customer\n";
        // list of stores by the # of messages they have received
        for (int i = 0; i < seller.getStores().size(); i++) {
            // prints name of each of the seller's stores one at a time
            String store = seller.getStores().get(i);
            for (int j = 0; j < customers.size(); j++) {
                // goes through each customer checking if they have message a
                // store in this seller and if so prints
                if (customers.get(j).getStores().contains(seller.getStores().get(i))) {
                    sorted_customers.add(customers.get(j).getEmail());
                    int index = customers.get(j).getStores().indexOf(store);
                    sorted_nums.add(customers.get(j).getnumMSG().get(index));


//TODO: need to m,ake this add occureneces accross cutomers
// look  at to make sure it finds the max at the correct level, per store
                    int indexOfMap =
                            customers.get(j).getStores().indexOf(store);
                    // customers.get(j) is a customer with a store that the
                    // seller has
                    // number of messages sent to that store and the 5 most
                    // common work
                    //using this for convenience
                    HashMap<String, Integer> tempMap =
                            customers.get(j).getMaps().get(indexOfMap);
                    ArrayList<Integer> values =
                            (ArrayList<Integer>) tempMap.values();
                    String[] keys =
                            (String[]) customers.get(j).getMaps().get(indexOfMap).keySet().toArray();
                    for (int k = 0; k < keys.length; k++) {
                        if (values.get(k) > max1) {
                            max1 = values.get(k);
                            str1 = keys[k];
                        } else if (values.get(k) > max2) {
                            max2 = values.get(k);
                            str2 = keys[k];
                        } else if (values.get(k) > max3) {
                            max3 = values.get(k);
                            str3 = keys[k];
                        } else if (values.get(k) > max4) {
                            max4 = values.get(k);
                            str4 = keys[k];
                        } else if (values.get(k) > max5) {
                            max5 = values.get(k);
                            str5 = keys[k];
                        }
                    }
                }
            }
            most_common_words =
                    str1 + ", " + str2 + "," + str3 + "," + str4 + "," + str5;
            common_words.add(most_common_words);
            max1 = -1;
            str1 = "";
            max2 = -1;
            str2 = "";
            max3 = -1;
            str3 = "";
            max4 = -1;
            str4 = "";
            max5 = -1;
            str5 = "";
        }
        sorted_customers = sort_Store(sorted_customers, sorted_nums);
        sorted_nums = sort(sorted_nums, sorted_customers);
        for (int i = 0; i < seller.getStores().size(); i++) {
            str += seller.getStores().get(i) + ":\n";
            for (int j = 0; j < sorted_customers.size(); j++) {
                str += sorted_customers.get(j) + " sent " + sorted_nums.get(j) + "messages";
            }
            str += " the 5 most common words are:\n";
            str += common_words.get(i);
        }
        return str;
    }

    public String getStats(Customer cust) {
        String str = "Messages each store has received\n";
        // list of stores by the # of messages they have received
        for (int i = 0; i < stores.size(); i++) {
            // goes through each store ever created and prints the number of
            // messages it has received
            str += stores.get(i) + ": " + numMSG.get(i) + " messages\n";
        }
        str += "Stores you have messaged:\n";
        for (int i = 0; i < cust.getStores().size(); i++) {
            // prints the number of messages this custoemr has sent to each
            // of the stores it has messaged
            str += cust.getStores().get(i) + ": " + cust.getnumMSG().get(i) + " messages\n";
        }
        return str;
    }

    public ArrayList<Integer> sort(ArrayList<Integer> nums,
                                   ArrayList<String> stores1) {
        int max_index = 0;
        for (int i = 0; i < nums.size() - 1; i++) {
            max_index = i;
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(j) > nums.get(max_index)) {
                    max_index = j;
                }
            }
            int temp = nums.get(max_index);
            nums.set(max_index, nums.get(i));
            nums.set(i, temp);
            String temp1 = stores1.get(max_index);
            stores1.set(max_index, stores1.get(i));
            stores1.set(i, temp1);

        }
        return nums;
    }

    public String sortDashboard(Customer cust) {
        ArrayList<String> sorted_stores = new ArrayList<String>();
        sorted_stores.addAll(stores);
        ArrayList<Integer> sorted_nums = new ArrayList<Integer>();
        sorted_nums.addAll(numMSG);
        sorted_stores = sort_Store(sorted_stores, sorted_nums);
        sorted_nums = sort(sorted_nums, sorted_stores);


        String str = "Messages each store has received\n";
        // list of stores by the # of messages they have received sorted in
        // descending order
        for (int i = 0; i < sorted_stores.size(); i++) {
            // goes through each store ever created and prints the number of
            // messages it has received
            str += sorted_stores.get(i) + ": " + sorted_nums.get(i) + " " +
                    "messages\n";
        }
        str += "Stores you have messaged:\n";
        // list of stores this customer has messaged sorted in descending
        // order by number of messages sne to store
        ArrayList<String> sorted_customer_stores = new ArrayList<String>();
        sorted_customer_stores.addAll(cust.getStores());
        ArrayList<Integer> sorted_customer_nums = new ArrayList<Integer>();
        sorted_customer_nums.addAll(cust.getnumMSG());
        sorted_customer_stores = sort_Store(sorted_customer_stores,
                sorted_customer_nums);
        for (int i = 0; i < sorted_customer_stores.size(); i++) {
            // prints the number of messages this customer has sent to each
            // of the stores it has messaged
            str += sorted_customer_stores.get(i) + ": " + sorted_customer_nums.get(i) + " messages\n";
        }
        return str;
    }

    public ArrayList<String> sort_Store(ArrayList<String> stores1,
                                        ArrayList<Integer> nums) {
        int max_index = 0;
        for (int i = 0; i < nums.size() - 1; i++) {
            max_index = i;
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(j) > nums.get(max_index)) {
                    max_index = j;
                }
            }
            int temp = nums.get(max_index);
            nums.set(max_index, nums.get(i));
            nums.set(i, temp);
            String temp1 = stores1.get(max_index);
            stores1.set(max_index, stores1.get(i));
            stores1.set(i, temp1);

        }
        return stores1;
    }
}