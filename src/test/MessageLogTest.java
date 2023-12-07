import edu.Purdue.CS180.Gr2.Message;
import edu.Purdue.CS180.Gr2.MessageLog;
import edu.Purdue.CS180.Gr2.data.Customer;
import edu.Purdue.CS180.Gr2.data.Seller;
import org.junit.Before;
import org.junit.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.util.ArrayList;

import static org.junit.Assert.*;

public class MessageLogTest {

    public void wipeMessages() {
        try {
            Path directory = Paths.get("data/messages");
            Files.walkFileTree(directory, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult visitFile(Path file,
                                                 BasicFileAttributes attrs) throws IOException {
                    Files.delete(file);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult postVisitDirectory(Path dir,
                                                          IOException exc) throws IOException {
                    Files.delete(dir);
                    return FileVisitResult.CONTINUE;
                }
            });
            Files.createDirectories(directory);
        } catch (Exception ignored) {
        }
    }

    @Before
    public void setUp() {
        // Wipe
        wipeMessages();

        // Initialize the edu.Purdue.CS180.Gr2.MessageLog instance
    }

    @Test
    public void testUpdateMessages() {
        // Insert data
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter("data/messages/" + "test2" +
                             "-test1.json"))) {
            pw.print("{\"users\":[\"test2@purdue.edu\",\"test1@purdue.edu\"],"
                    + "\"messages\":[{\"senderEmail\":\"test2@purdue.edu\"," +
                    "\"receiverEmail\":\"test1@purdue.edu\"," +
                    "\"senderView\":\"Hello!\",\"receiverView\":\"Hello!\"," +
                    "\"timestamp\":1701446445,\"edited\":false}]}");
        } catch (Exception ignored) {
        }

        // Call the method to be tested
        MessageLog.getInstance().updateMessages();

        // Check if the messages have been updated correctly
        ArrayList<Message> messages = MessageLog.getInstance().getMessages();

        Message message = messages.get(0);
        assertEquals("test2@purdue.edu", message.getSenderEmail());
        assertEquals("test1@purdue.edu", message.getReceiverEmail());
        assertEquals("Hello!", message.getSenderView());
        assertEquals("Hello!", message.getReceiverView());
        assertEquals(1701446445, message.getTimestamp());
        assertFalse(message.isEdited());

        // Insert some more data
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter("data/messages/" + "test3" +
                             "-test2.json"))) {
            pw.print("{\"users\":[\"test3@purdue.edu\",\"test2@purdue.edu\"],"
                    + "\"messages\":[{\"senderEmail\":\"test3@purdue.edu\"," +
                    "\"receiverEmail\":\"test2@purdue.edu\"," +
                    "\"senderView\":\"Hello!\",\"receiverView\":\"Hello!\"," +
                    "\"timestamp\":1701446785,\"edited\":false}]}");
        } catch (Exception ignored) {
        }

        MessageLog.getInstance().updateMessages();

        messages = MessageLog.getInstance().getMessages();

        message = messages.get(messages.size() - 1);

        assertEquals("test3@purdue.edu", message.getSenderEmail());
        assertEquals("test2@purdue.edu", message.getReceiverEmail());
        assertEquals("Hello!", message.getSenderView());
        assertEquals("Hello!", message.getReceiverView());
        assertEquals(1701446785, message.getTimestamp());
        assertFalse(message.isEdited());
    }

    @Test
    public void testSendMessage() {
        // Create users
        Customer user1 = new Customer("test1@purdue.edu", "test");
        Seller user2 = new Seller("test2@purdue.edu", "test");

        long timestamp = Instant.now().getEpochSecond();
        MessageLog.getInstance().sendMessage("Hello!", user2, user1);

        // Check if the message has been sent correctly
        MessageLog.getInstance().updateMessages();
        ArrayList<Message> messages = MessageLog.getInstance().getMessages();

        Message latestMessage = messages.get(messages.size() - 1);

        assertEquals(user2.getEmail(), latestMessage.getSenderEmail());
        assertEquals(user1.getEmail(), latestMessage.getReceiverEmail());
        assertEquals("Hello!", latestMessage.getSenderView());
        assertEquals("Hello!", latestMessage.getReceiverView());
        assertEquals(timestamp, latestMessage.getTimestamp());
        assertFalse(latestMessage.isEdited());

        Customer user3 = new Customer("test3@purdue.edu", "test");

        timestamp = Instant.now().getEpochSecond();
        MessageLog.getInstance().sendMessage("Hello!", user3, user2);

        // Check if the message has been sent correctly
        MessageLog.getInstance().updateMessages();
        messages = MessageLog.getInstance().getMessages();
        latestMessage = messages.get(messages.size() - 1);

        assertEquals(user3.getEmail(), latestMessage.getSenderEmail());
        assertEquals(user2.getEmail(), latestMessage.getReceiverEmail());
        assertEquals("Hello!", latestMessage.getSenderView());
        assertEquals("Hello!", latestMessage.getReceiverView());
        assertEquals(timestamp, latestMessage.getTimestamp());
        assertFalse(latestMessage.isEdited());
    }

    @Test
    public void testEditMessage() {

        // Call the method to be tested
        Customer user1 = new Customer("test1@purdue.edu", "test");
        Seller user2 = new Seller("test2@purdue.edu", "test");

        MessageLog.getInstance().sendMessage("Hello!", user2, user1);

        MessageLog.getInstance().editMessage("Hello!", "Hey!",
                user2.getEmail(), user1.getEmail());

        // Check if the message has been edited correctly
        MessageLog.getInstance().updateMessages();
        ArrayList<Message> messages = MessageLog.getInstance().getMessages();

        Message latestMessage = messages.get(messages.size() - 1);

        assertEquals("Hey!", latestMessage.getSenderView());
        assertEquals("Hey!", latestMessage.getReceiverView());
        assertTrue(latestMessage.isEdited());


        MessageLog.getInstance().editMessage("Hey!", "Hello!",
                user2.getEmail(), user1.getEmail());

        // Check if the message has been edited correctly
        MessageLog.getInstance().updateMessages();
        messages = MessageLog.getInstance().getMessages();

        latestMessage = messages.get(messages.size() - 1);

        assertEquals("Hello!", latestMessage.getSenderView());
        assertEquals("Hello!", latestMessage.getReceiverView());
        assertTrue(latestMessage.isEdited());

        MessageLog.getInstance().sendMessage("How are you?", user1, user2);

        boolean result = MessageLog.getInstance().editMessage("How are you?",
                "I'm fine, thanks!", user1.getEmail() + "123",
                user2.getEmail());

        assertFalse(result);

        result = MessageLog.getInstance().editMessage("How are you?",
                "I'm " + "fine, thanks!", user1.getEmail(),
                user2.getEmail() + "123");

        assertFalse(result);

        result = MessageLog.getInstance().editMessage("123", "I'm fine, " +
                "thanks!", user1.getEmail(), user2.getEmail());

        assertFalse(result);
    }

    @Test
    public void testImportMessages() {
        // Make import file
        try (PrintWriter pw = new PrintWriter(new FileWriter("input.txt"))) {
            pw.println("bob@purdue.edu 2023-11-11 00:48:42 Hey!");
            pw.println("jake@purdue.edu 2023-11-11 00:51:10 Hey there!");
            pw.println("bob@purdue.edu 2023-11-11 00:53:17 Do you still have "
                    + "item #8?");
            pw.println("jake@purdue.edu 2023-11-11 01:24:30 Yes! Are you " +
                    "interested?");
            pw.println("bob@purdue.edu 2023-11-11 01:25:10 Yes, I am!");
            pw.print("jake@purdue.edu 2023-11-11 01:25:30 Great! Let's meet " + "up in that case.");
        } catch (Exception ignored) {
        }

        // Call the method to be tested
        boolean a = new MessageLog().importMessages("input.txt");

        // Check if import was successful
        assertTrue(a);

        // Check if the messages have been imported correctly
        MessageLog.getInstance().updateMessages();
        ArrayList<Message> messages = MessageLog.getInstance().getMessages();

        Message message = messages.get(0);
        assertEquals("bob@purdue.edu", message.getSenderEmail());
        assertEquals("jake@purdue.edu", message.getReceiverEmail());
        assertEquals("Hey!", message.getSenderView());
        assertEquals("Hey!", message.getReceiverView());
        assertEquals(1699681722, message.getTimestamp());
        assertFalse(message.isEdited());

        message = messages.get(1);
        assertEquals("jake@purdue.edu", message.getSenderEmail());
        assertEquals("bob@purdue.edu", message.getReceiverEmail());
        assertEquals("Hey there!", message.getSenderView());
        assertEquals("Hey there!", message.getReceiverView());
        assertEquals(1699681870, message.getTimestamp());
        assertFalse(message.isEdited());

        message = messages.get(2);
        assertEquals("bob@purdue.edu", message.getSenderEmail());
        assertEquals("jake@purdue.edu", message.getReceiverEmail());
        assertEquals("Do you still have item #8?", message.getSenderView());
        assertEquals("Do you still have item #8?", message.getReceiverView());
        assertEquals(1699681997, message.getTimestamp());
        assertFalse(message.isEdited());

        message = messages.get(3);
        assertEquals("jake@purdue.edu", message.getSenderEmail());
        assertEquals("bob@purdue.edu", message.getReceiverEmail());
        assertEquals("Yes! Are you interested?", message.getSenderView());
        assertEquals("Yes! Are you interested?", message.getReceiverView());
        assertEquals(1699683870, message.getTimestamp());
        assertFalse(message.isEdited());

        message = messages.get(4);
        assertEquals("bob@purdue.edu", message.getSenderEmail());
        assertEquals("jake@purdue.edu", message.getReceiverEmail());
        assertEquals("Yes, I am!", message.getSenderView());
        assertEquals("Yes, I am!", message.getReceiverView());
        assertEquals(1699683910, message.getTimestamp());
        assertFalse(message.isEdited());

        message = messages.get(5);
        assertEquals("jake@purdue.edu", message.getSenderEmail());
        assertEquals("bob@purdue.edu", message.getReceiverEmail());
        assertEquals("Great! Let's meet up in that case.",
                message.getSenderView());
        assertEquals("Great! Let's meet up in that case.",
                message.getReceiverView());
        assertEquals(1699683930, message.getTimestamp());
        assertFalse(message.isEdited());

        Path filePath = Paths.get("input.txt");
        try {
            Files.delete(filePath);
        } catch (IOException ignored) {
        }
    }

    @Test
    public void testExportMessages() {
        // Insert data
        Customer user1 = new Customer("test1@purdue.edu", "test");
        Seller user2 = new Seller("test2@purdue.edu", "test");

        long timestamp = Instant.now().getEpochSecond();

        MessageLog.getInstance().sendMessage("Hello!", user2, user1);
        MessageLog.getInstance().sendMessage("Hey!", user1, user2);
        MessageLog.getInstance().sendMessage("How are you?", user2, user1);
        MessageLog.getInstance().sendMessage("I'm fine, thanks!", user1, user2);

        // Call the method to be tested
        String result =
                MessageLog.getInstance().exportMessages(user1.getEmail(),
                        user2.getEmail(), "output.txt");

        // Check if export was successful
        assertEquals("output.txt", result);

        // Check if the messages have been exported correctly
        Path path = Paths.get("output.txt");

        try {
            String content = Files.readString(path);

            assertEquals(("test1@purdue.edu,test2@purdue.edu,Message,Time," + "Edited\r\n" +
                    "test2@purdue.edu,test1@purdue.edu,Hello!," + timestamp + ",false\r\n" +
                    "test1@purdue.edu,test2@purdue.edu,Hey!," + timestamp + ",false\r\n" +
                    "test2@purdue.edu,test1@purdue.edu,How are you?," + timestamp + ",false\r\n" +
                    "test1@purdue.edu,test2@purdue.edu,I'm fine, " + "thanks!," + timestamp + ",false\r\n")
                    , content);
        } catch (Exception ignored) {
        }

        try {
            Files.delete(path);
        } catch (IOException ignored) {
        }
    }

    @Test
    public void testDeleteMessage() {
        // Create users
        Customer user1 = new Customer("test1@purdue.edu", "test");
        Seller user2 = new Seller("test2@purdue.edu", "test");

        // Send a message
        MessageLog.getInstance().sendMessage("Hello!", user2, user1);

        // Delete the message
        boolean a = MessageLog.getInstance().deleteMessage("Hello!",
                user2.getEmail(), user1.getEmail());

        assertTrue(a);

        // Check if the message has been deleted correctly
        MessageLog.getInstance().updateMessages();
        ArrayList<Message> messages = MessageLog.getInstance().getMessages();
        Message message = messages.get(messages.size() - 1);

        assertEquals("", message.getSenderView());
        assertEquals("Hello!", message.getReceiverView());
    }
}