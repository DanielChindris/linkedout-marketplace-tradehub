import javax.json.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David Panek,  Aniruddh Srivastava
 * @version 11/13/23
 */
public class MessageLog {
    private static final Object lock = new Object();
    //fields
    // each store that has ever been created
    private static ArrayList<String> stores = new ArrayList<>();
    // num of messages each store has received, keeps track of the number of
    // messages each store has received for the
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

    private static MessageLog instance;

    //constructor
    public MessageLog(ArrayList<Message> pMessages) {
        messages = pMessages;
        File dir = new File("temp");
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    public MessageLog() {
        messages = new ArrayList<>();
        this.updateMessages();
        File dir = new File("temp");
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    public static MessageLog getInstance() {
        if (instance == null) {
            instance = new MessageLog();
        }
        return instance;
    }

    public static void addStore(String store) {
        // used to add a store to stores arraylist when a new one is created
        if (!stores.contains(store)) {
            MessageLog.stores.add(store);
            MessageLog.numMSG.add(0);
        }
    }

    public static void addSeller(Seller seller) {
        // used to add a store to stores arraylist when a new one is created
        if (!sellers.contains(seller)) {
            MessageLog.sellers.add(seller);
        }
    }

    public static void addCustomer(Customer customer) {
        // used to add a store to stores arraylist when a new one is created
        if (!customers.contains(customer)) {
            MessageLog.customers.add(customer);
        }
    }

    /**
     * Lists all the names of the files in a specified directory.
     *
     * @param directoryPath The path of the directory to list the files from.
     * @return A list of file names in the specified directory. Returns null
     * if an IOException occurs.
     */
    public static List<String> listFilesInDirectory(String directoryPath) {
        try {
            return Files.list(Paths.get(directoryPath)).filter(Files::isRegularFile).map(Path::getFileName).map(Path::toString).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }

    public void setMessages(ArrayList<Message> messages) {
        messages = messages;
    }

    public void createNewFile(String fileName, String email1, String email2) {
        synchronized (lock) {
            try (FileWriter fileWriter = new FileWriter(fileName)) {
                JsonWriter writer = Json.createWriter(fileWriter);
                JsonObjectBuilder chatBuilder = Json.createObjectBuilder();
                // Add the sender and receiver email to the "users" field.
                chatBuilder.add("users", Json.createArrayBuilder().add(
                        email1).add(email2));
                // Initialize the "messages" field as an empty array.
                chatBuilder.add("messages", Json.createArrayBuilder());
                writer.writeObject(chatBuilder.build());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Locates a file based on the sender's and receiver's email addresses.
     * If the file does not exist, it creates a new one.
     *
     * @param user1email The email address of the sender.
     * @param user2email The email address of the receiver.
     * @return The absolute path of the file.
     */
    private String locateFile(String user1email, String user2email) {

        String user1 = user1email.split("@")[0];
        String user2 = user2email.split("@")[0];

        File file1 = new File("data/messages/" + user1 + "-" + user2 + ".json");
        File file2 = new File("data/messages/" + user2 + "-" + user1 + ".json");

        if (file1.exists()) {
            return file1.getAbsolutePath();
        } else if (file2.exists()) {
            return file2.getAbsolutePath();
        } else {
            try {
                file1.createNewFile();
                createNewFile(file1.getAbsolutePath(), user1email, user2email);
            } catch (IOException e) {
                e.printStackTrace();
            }
            return file1.getAbsolutePath();
        }
    }

    /**
     * Checks if a file is empty or not.
     *
     * @param filePath The path of the file to be checked.
     * @return true if the file is empty, false otherwise. If an IOException
     * occurs, the method will return false.
     */
    public boolean isFileEmpty(Path filePath) {
        try {
            return Files.size(filePath) == 0;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Stores a message in a JSON file.
     *
     * @param senderEmail   the email of the sender
     * @param receiverEmail the email of the receiver
     * @param senderView    the message to be stored
     * @param receiverView  the message to be stored
     * @param timestamp     the timestamp of the message
     * @param edited        a Boolean value indicating whether the message
     *                      was edited
     */
    private void storeSentMessage(String senderEmail, String receiverEmail,
                                  String senderView, String receiverView,
                                  long timestamp, Boolean edited) {
        // Locate the file based on the sender's and receiver's email addresses.
        String fileName = locateFile(senderEmail, receiverEmail);

        // Read the existing messages from the file.
        try (FileReader fileReader = new FileReader(fileName); JsonReader reader = Json.createReader(fileReader)) {
            JsonObject existingMessagesObject = reader.readObject();
            JsonArray existingMessages = existingMessagesObject.getJsonArray(
                    "messages");
            // Create a new JSON object for the new message.
            JsonObject newMessage = Json.createObjectBuilder().add(
                    "senderEmail", senderEmail).add("receiverEmail",
                    receiverEmail).add("senderView", senderView).add(
                    "receiverView", receiverView).add("timestamp",
                    timestamp).add("edited", edited).build();

            // Add the new message to the existing messages.
            JsonArrayBuilder messagesBuilder =
                    Json.createArrayBuilder(existingMessages);
            messagesBuilder.add(newMessage);
            JsonArray messages = messagesBuilder.build();

            // Update the "messages" field in the JSON file with the new messages array.
            JsonObject updatedMessagesObject =
                    Json.createObjectBuilder(existingMessagesObject).remove(
                            "messages").add("messages", messages).build();

            // Write the updated messages object to the file.
            synchronized (lock) {
                try (FileWriter fileWriter = new FileWriter(fileName)) {
                    JsonWriter writer = Json.createWriter(fileWriter);
                    writer.writeObject(updatedMessagesObject);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Add the new message to the messages list in memory.
        messages.add(new Message(senderEmail, receiverEmail, senderView,
                receiverView, timestamp, edited));
    }

    public void sendMessage(String msg, Customer sender, Seller receiver,
                            String store) {
        // when the user selects a store to message just store that so this
        // method can work, makes this a lot easier

        storeSentMessage(sender.getEmail(), receiver.getEmail(), msg, msg,
                Instant.now().getEpochSecond(), false);
        try {
            //my stuff
            File tempStat = new File("data" + "/tempStats.csv");
            PrintWriter statWriter = new PrintWriter(new FileWriter(tempStat,
                    true));

            File oldStat = new File("data/" + receiver.getEmail() + "stats" +
                    ".csv");
            BufferedReader br = new BufferedReader(new FileReader(oldStat));
            boolean noStore = true;
            // go through seller's stores
            String line = br.readLine();
            while (line != null) {
                String str = line;
                if (line.startsWith(store)) {
                    noStore = false;
                    // gets rid of the store name from the list of customers
                    String storeName = line.substring(0, line.indexOf(":"));
                    line = line.substring(line.indexOf(":"));
                    // creates a list of each customer and the number of msgs
                    // they have sent to that store
                    //CustomerName:# messages,CustomerName:# messages,
                    // CustomerName:# messages
                    String[] senders = line.split(",");
                    str = storeName + ":";
                    //searches the customers that messaged this store to find
                    // the one that sent this msg
                    for (int i = 0; i < senders.length; i++) {
                        //if the element starts with the customer's email
                        if (senders[i].startsWith(sender.getEmail())) {
                            int occurrences =
                                    Integer.parseInt(senders[i].substring(senders[i].indexOf(":")));
                            // adds the new number of messages that store
                            // received from this customer
                            str += senders[i].substring(0,
                                    senders[i].indexOf(":")) + ":" + (occurrences + 1) + ",";
                        } else {
                            str += senders[i] + ",";
                        }
                    }
                    str = str.substring(0, str.length() - 1);
                }
                // writes each of the seller's stores and the number of msg
                // each customer sent to that store to a
                // temp csv
                statWriter.println(str);
                statWriter.flush();
                line = br.readLine();
            }
            if (noStore) {
                statWriter.println(store + ":" + sender.getEmail() + ":" + 1);
                statWriter.flush();
            }
            oldStat.delete();
            tempStat.renameTo(oldStat);

            // goes through the message to adjust the occurrences of each
            // word in the store messagelog

            String[] words = msg.split(" "); // gets each word in the message
            TreeMap<String, Integer> map = new TreeMap<>();
            for (int i = 0; i < words.length; i++) {
                if (map.containsKey(words[i])) {
                    map.replace(words[i], map.get(words[i]) + 1);
                } else {
                    map.put(words[i], 1);
                }
            }
            // TOD create loop to add the already established words in the
            // old word csv to the map
            File tempWord = new File("data" + "/tempWords.csv");
            PrintWriter wordsWriter = new PrintWriter(new FileWriter(tempWord
                    , true));

            File oldWord = new File("data" + "/" + store + "words.csv");
            BufferedReader reader = new BufferedReader(new FileReader(oldWord));
            line = reader.readLine();
            while (line != null) {
                String word = line.substring(0, line.indexOf(":"));
                int numWord = Integer.parseInt(line.substring(line.indexOf(
                        ":")));
                if (map.containsKey(word)) {
                    map.replace(word, map.get(word) + numWord);
                } else {
                    map.put(word, numWord);
                }
                line = reader.readLine();
            }
            LinkedHashMap<String, Integer> sortedMap = map.entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .collect(Collectors.toMap(
                            Map.Entry::getKey,
                            Map.Entry::getValue,
                            (oldValue, newValue) -> oldValue,
                            LinkedHashMap::new));

            System.out.println(sortedMap);
            //TOD: create loop to write the word(key) : the number of times
            // that word appears (value) to the csv
            for (Map.Entry<String, Integer> mapElement : sortedMap.entrySet()) {
                String word = mapElement.getKey();
                int num = mapElement.getValue();
                wordsWriter.println(word + ":" + num);
                wordsWriter.flush();
            }
            //renames the temp files to finalize the replacement of the
            // outdated file
            oldWord.delete();
            tempWord.renameTo(oldWord);

            // creates customer csv
            File tempCustomer = new File("data" + "/tempCustomer.csv");
            PrintWriter customerWriter =
                    new PrintWriter(new FileWriter(tempCustomer, true));

            File oldCustomer = new File("data/" + sender.getEmail() + ".csv");
            BufferedReader brCustomer =
                    new BufferedReader(new FileReader(oldCustomer));
            noStore = true;
            line = brCustomer.readLine();
            while (line != null) {
                String str = line;
                if (line.startsWith(store)) {
                    noStore = false;
                    // gets rid of the store name from the list of customers
                    String storeName = line.substring(0, line.indexOf(":"));
                    int num = Integer.parseInt(line.substring(line.indexOf(
                            ":"))) + 1;
                    //storeName:# messages sent
                    str = storeName + ":" + num;
                    //searches the customers that messaged this store to find
                    // the one that sent this msg
                }
                // writes each of the seller's stores and the number of msg
                // each customer sent to that store to a
                // temp csv
                customerWriter.println(str);
                customerWriter.flush();
                line = brCustomer.readLine();
            }
            if (noStore) {
                statWriter.println(store + ":" + 1);
                statWriter.flush();
            }
            oldCustomer.delete();
            tempCustomer.renameTo(oldCustomer);

            //creates stores csv
            File tempStore = new File("data" + "/tempStore.csv");
            PrintWriter storeWriter =
                    new PrintWriter(new FileWriter(tempStore, true));

            File oldStore = new File("data/" + "store" + ".csv");
            BufferedReader brStore =
                    new BufferedReader(new FileReader(oldStore));
            noStore = true;
            line = brStore.readLine();
            while (line != null) {
                String str = line;
                if (line.startsWith(store)) {
                    noStore = false;
                    // gets rid of the store name from the list of customers
                    String storeName = line.substring(0, line.indexOf(":"));
                    int num = Integer.parseInt(line.substring(line.indexOf(
                            ":"))) + 1;
                    //storeName:# messages sent
                    str = storeName + ":" + num;
                    //searches the customers that messaged this store to find
                    // the one that sent this msg
                }
                // writes each of the seller's stores and the number of msg
                // each customer sent to that store to a
                // temp csv
                storeWriter.println(str);
                storeWriter.flush();
                line = brStore.readLine();
            }
            if (noStore) {
                storeWriter.println(store + ":" + 1);
                storeWriter.flush();
            }
            oldStore.delete();
            tempStore.renameTo(oldStore);
            //end of my stuff

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // sendMessage method for when a Customer directly messages a Seller
    // rather than through a store
    public void sendMessage(String msg, Customer sender, Seller receiver) {
        // when the user selects a store to message just store that so this
        // method can work, makes this a lot easier

        storeSentMessage(sender.getEmail(), receiver.getEmail(), msg, msg,
                Instant.now().getEpochSecond(), false);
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
        storeSentMessage(sender.getEmail(), receiver.getEmail(), msg, msg,
                Instant.now().getEpochSecond(), false);
    }

    /**
     * Checks if a message exists.
     *
     * @param senderView    the message to be deleted
     *                      (the message as seen by the sender)
     * @param senderEmail   the email of the sender
     * @param receiverEmail the email of the receiver
     * @return a Boolean value indicating whether the message was deleted
     */
    private boolean checkIfMessageExists(String senderEmail,
                                         String receiverEmail,
                                         String senderView) {
        for (Message message : messages) {
            if (message.getSenderEmail().equals(senderEmail) && message.getReceiverEmail().equals(receiverEmail) && message.getSenderView().equals(senderView)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Deletes a message.
     *
     * @param _message      the message to be deleted
     *                      (the message as seen by the sender)
     * @param senderEmail   the email of the sender
     * @param receiverEmail the email of the receiver
     * @return a Boolean value indicating whether the message was deleted
     */
    public boolean deleteMessage(String _message, String senderEmail,
                                 String receiverEmail) {

        if (!checkIfMessageExists(senderEmail, receiverEmail, _message)) {
            return false;
        }

        String fileName = locateFile(senderEmail, receiverEmail);

        try (FileReader fileReader = new FileReader(fileName); JsonReader reader = Json.createReader(fileReader)) {
            JsonObject existingMessagesObject = reader.readObject();
            JsonArray existingMessages = existingMessagesObject.getJsonArray(
                    "messages");
            JsonObjectBuilder messageBuilder = null;
            int index = 0;

            for (int i = 0; i < existingMessages.size(); i++) {
                JsonObject message = existingMessages.getJsonObject(i);
                if (message.getString("senderEmail").equals(senderEmail) && message.getString("receiverEmail").equals(receiverEmail) && message.getString("senderView").equals(_message)) {
                    messageBuilder = Json.createObjectBuilder(message);
                    messageBuilder.remove("senderView");
                    messageBuilder.add("senderView", "");
                    index = i;
                    break;
                }
            }

            JsonArrayBuilder messagesBuilder =
                    Json.createArrayBuilder(existingMessages);
            messagesBuilder.remove(index);
            messagesBuilder.add(messageBuilder.build());
            JsonArray messages = messagesBuilder.build();

            JsonObject updatedMessagesObject =
                    Json.createObjectBuilder(existingMessagesObject).remove(
                            "messages").add("messages", messages).build();

            synchronized (lock) {
                try (FileWriter fileWriter = new FileWriter(fileName)) {
                    JsonWriter writer = Json.createWriter(fileWriter);
                    writer.writeObject(updatedMessagesObject);
                }
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Edits a message for both participants.
     *
     * @param oldMessage the message to be edited
     *                   (the message as seen by the sender)
     * @param newMessage the new message
     * @param user1email the email of the sender
     * @param user2email the email of the receiver
     * @return a Boolean value indicating whether the message was edited
     * successfully
     */
    public boolean editMessage(String oldMessage, String newMessage,
                               String user1email, String user2email) {
        String fileName = locateFile(user1email, user2email);

        if (!checkIfMessageExists(user1email, user2email, oldMessage)) {
            return false;
        }

        try (FileReader fileReader = new FileReader(fileName); JsonReader reader = Json.createReader(fileReader)) {
            JsonObject existingMessagesObject = reader.readObject();
            JsonArray existingMessages = existingMessagesObject.getJsonArray(
                    "messages");
            JsonObjectBuilder messageBuilder = null;
            int index = 0;

            for (int i = 0; i < existingMessages.size(); i++) {
                JsonObject message = existingMessages.getJsonObject(i);
                if (message.getString("senderEmail").equals(user1email) && message.getString("receiverEmail").equals(user2email) && message.getString("senderView").equals(oldMessage)) {
                    messageBuilder = Json.createObjectBuilder(message);
                    messageBuilder.remove("senderView");
                    messageBuilder.add("senderView", newMessage);
                    messageBuilder.remove("receiverView");
                    messageBuilder.add("receiverView", newMessage);
                    messageBuilder.remove("edited");
                    messageBuilder.add("edited", true);
                    index = i;
                    break;
                }
            }

            JsonArrayBuilder messagesBuilder =
                    Json.createArrayBuilder(existingMessages);
            messagesBuilder.remove(index);
            messagesBuilder.add(messageBuilder.build());
            JsonArray messages = messagesBuilder.build();

            JsonObject updatedMessagesObject =
                    Json.createObjectBuilder(existingMessagesObject).remove(
                            "messages").add("messages", messages).build();

            synchronized (lock) {
                try (FileWriter fileWriter = new FileWriter(fileName)) {
                    JsonWriter writer = Json.createWriter(fileWriter);
                    writer.writeObject(updatedMessagesObject);
                }
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates the list of messages by reading from all JSON files in the
     * "data/messages" directory.
     * Each JSON file contains an array of messages. Each message is a JSON
     * object with the following properties:
     * - senderEmail: The email address of the sender.
     * - receiverEmail: The email address of the receiver.
     * - senderView: The message as seen by the sender.
     * - receiverView: The message as seen by the receiver.
     * - timestamp: The timestamp of the message.
     * - edited: A boolean value indicating whether the message was edited.
     * If a message does not already exist in the list, it is added to the list.
     */
    public void updateMessages() {
        String[] files =
                listFilesInDirectory("data/messages").toArray(new String[0]);
        messages = new ArrayList<>();

        for (String fileName : files) {
            try (FileReader fileReader =
                         new FileReader("data/messages/" + fileName); JsonReader reader = Json.createReader(fileReader)) {
                JsonObject existingMessagesObject = reader.readObject();
                JsonArray existingMessages =
                        existingMessagesObject.getJsonArray("messages");

                for (int i = 0; i < existingMessages.size(); i++) {
                    JsonObject message = existingMessages.getJsonObject(i);
                    String senderEmail = message.getString("senderEmail");
                    String receiverEmail = message.getString("receiverEmail");
                    String senderView = message.getString("senderView");
                    String receiverView = message.getString("receiverView");
                    long timestamp =
                            message.getJsonNumber("timestamp").longValue();
                    boolean edited = message.getBoolean("edited");

                    if (!checkIfMessageExists(senderEmail, receiverEmail,
                            senderView)) {
                        messages.add(new Message(senderEmail, receiverEmail,
                                senderView, receiverView, timestamp, edited));
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Returns the messages exchanged between two users as an array of Strings.
     * The method first updates the messages, then iterates through each
     * message.
     * If the message is between the two specified users, it formats the
     * timestamp and adds the sender's email,
     * the formatted timestamp, and the message to the array.
     * If the message view is empty, it skips the message.
     *
     * @param user1email The email address of the first user.
     * @param user2email The email address of the second user.
     * @return An array of Strings, where each String is a formatted message.
     */
    public String[] getMessages(String user1email, String user2email) {
        this.updateMessages();
        ArrayList<String> messagesList = new ArrayList<>();
        for (Message message : messages) {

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
                messagesList.add(message.getSenderEmail() + " " + formattedDateTime + " " + message.getSenderView().replaceAll(";", ","));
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
                messagesList.add(message.getSenderEmail() + " " + formattedDateTime + " " + message.getReceiverView().replaceAll(";", ","));
            }
        }
        return messagesList.toArray(new String[0]);
    }

    /**
     * Imports messages from a text file and stores them in a JSON file.
     * The text file should contain messages between two unique email addresses.
     * Each line in the text file should match the pattern "(\\S+) (\\d{4}-\\d
     * {2}-\\d{2} \\d{2}:\\d{2}:\\d{2}) (.*)".
     * The method reads the text file, creates a JSON object for each message,
     * and adds the JSON objects to a JSON array.
     * The JSON array is then stored in a JSON file.
     *
     * @param fileName The name of the text file to import messages from.
     * @return A boolean value indicating whether the import was successful.
     * Returns false if the file does not exist, is not a text file, or does
     * not contain messages between two unique email addresses.
     */
    public boolean importMessages(String fileName) {
        if (!(new File(fileName).isFile())) {
            System.out.println("File does not exist");
            return false;
        }

        if (!fileName.endsWith(".txt")) {
            System.out.println("Error: The file is not a txt file.");
            return false;
        }

        String patternString =
                "(\\S+) (\\d{4}-\\d{2}-\\d{2} " + "\\d{2}:\\d{2}:\\d{2})"
                        + " (.*)";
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

        try (BufferedReader bfr =
                     new BufferedReader(new FileReader(fileName))) {
            try (FileReader fileReader = new FileReader(locateFile(user1Email
                    , user2Email)); JsonReader reader =
                         Json.createReader(fileReader)) {
                String line;

                JsonObject existingMessagesObject = reader.readObject();
                JsonArray existingMessages =
                        existingMessagesObject.getJsonArray("messages");
                JsonArrayBuilder messagesBuilder =
                        Json.createArrayBuilder(existingMessages);

                while ((line = bfr.readLine()) != null) {
                    Matcher matcher = pattern.matcher(line);

                    String email;
                    String time;
                    String message;

                    if (matcher.find()) {
                        email = matcher.group(1);
                        time = matcher.group(2);
                        message = matcher.group(3);
                    } else {
                        return false;
                    }

                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                    LocalDateTime dateTime = LocalDateTime.parse(time,
                            formatter);
                    Instant instant =
                            dateTime.atZone(ZoneId.systemDefault()).toInstant();


                    if (email.equals(user1Email)) {
                        JsonObjectBuilder messageBuilder =
                                Json.createObjectBuilder().add("senderEmail",
                                        user1Email).add("receiverEmail",
                                        user2Email).add("senderView",
                                        message).add("receiverView", message).add("timestamp", instant.getEpochSecond()).add("edited", false);
                        messagesBuilder.add(messageBuilder.build());
                    } else if (email.equals(user2Email)) {
                        JsonObjectBuilder messageBuilder =
                                Json.createObjectBuilder().add("senderEmail",
                                        user2Email).add("receiverEmail",
                                        user1Email).add("senderView",
                                        message).add("receiverView", message).add("timestamp", instant.getEpochSecond()).add("edited", false);
                        messagesBuilder.add(messageBuilder.build());
                    }
                }

                JsonArray messages = messagesBuilder.build();
                JsonObject updatedMessagesObject =
                        Json.createObjectBuilder(existingMessagesObject).remove("messages").add("messages", messages).build();

                synchronized (lock) {
                    try (FileWriter fileWriter =
                                 new FileWriter(locateFile(user1Email,
                                         user2Email))) {
                        JsonWriter writer = Json.createWriter(fileWriter);
                        writer.writeObject(updatedMessagesObject);
                    }
                }
            }
        } catch (Exception e) {
            return false;
        }

        this.updateMessages();
        return true;
    }

    /**
     * Exports messages between two users to a CSV file.
     * The CSV file is named based on the users' email addresses and is
     * stored in the "data" directory.
     * Each line in the CSV file represents a message and contains the
     * sender's email, receiver's email, message, time, and edited status.
     *
     * @param user1email The email address of the first user.
     * @param user2email The email address of the second user.
     * @return The name of the CSV file where the messages were exported.
     */
    public String exportMessages(String user1email, String user2email) {
        this.updateMessages();
        String fileName =
                "data/" + user1email.split("@")[0] + "-" + user2email.split(
                        "@")[0] + ".csv";

        synchronized (lock) {
            try (PrintWriter pw =
                         new PrintWriter(new FileOutputStream(fileName))) {
                pw.println(user1email + "," + user2email + ",Message," +
                        "Time," + "Edited");

                for (Message message : messages) {
                    if ((message.getSenderEmail().equals(user1email) && message.getReceiverEmail().equals(user2email)) || (message.getReceiverEmail().equals(user1email) && message.getSenderEmail().equals(user2email))) {
                        pw.println(message.toCSVFormat(user1email));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return fileName;
    }

    public String getStats(Seller seller) {
        String str = "";
        try {
            File oldStat = new File("data/" + seller.getEmail() + "stats.csv");
            BufferedReader br = new BufferedReader(new FileReader(oldStat));
            String line = br.readLine();
            while (line != null) {
                String storeName = line.substring(0, line.indexOf(":"));
                str += storeName + ":\n";
                String[] customers = line.split("'");
                for (int i = 0; i < customers.length; i++) {
                    String customer = customers[i].substring(0,
                            customers[i].indexOf(":"));
                    int numMsg =
                            Integer.parseInt(customers[i].substring(customers[i].indexOf(":")));
                    str += customer + ": " + numMSG + "\n";
                }
                BufferedReader statsReader =
                        new BufferedReader(new FileReader(new File("data/" + storeName +
                        "words" + ".csv")));
                line = statsReader.readLine();
                str += "Most common words: \n";
                for (int i = 1; i <= 5; i++) {
                    str += i + ". " + line.substring(0, line.indexOf(":")) +
                            "\n";
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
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
        String str = "Messages each store has received:\n";
        try {
            BufferedReader br = new BufferedReader(new FileReader(new File(
                    "data/" + "store.csv")));
            String line = br.readLine();
            while (line != null) {
                String storeName = line.substring(0, line.indexOf(":"));
                int num = Integer.parseInt(line.substring(line.indexOf(":")));
                str += storeName + ": " + num + "\n";
            }
            str += "Stores you have messaged:\n";
            br = new BufferedReader(new FileReader(new File("data/" + cust.getEmail() + ".csv")));
            line = br.readLine();
            while (line != null) {
                String storeName = line.substring(0, line.indexOf(":"));
                int num = Integer.parseInt(line.substring(line.indexOf(":")));
                str += storeName + ": " + num + "\n";
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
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