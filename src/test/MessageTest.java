import edu.Purdue.CS180.Gr2.Message;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
public class MessageTest {
    @Test
    public void testConstructor() {
        Message message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "Hey!", "Hey!", 1699681722, false);

        assertEquals("Hey!", message.getSenderView());
        assertEquals("Hey!", message.getReceiverView());
        assertEquals(1699681722, message.getTimestamp());
        assertFalse(message.isEdited());
    }

    @Test
    public void testToCSVFormat() {
        Message message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "Hey!", "Hey!", 1699681722, false);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,Hey!," +
                "Hey!,1699681722,false", message.toCSVFormat());

        message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "Hey!", "Hey!", 1699681722, true);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,Hey!," +
                "Hey!,1699681722,true", message.toCSVFormat());

        message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "", "Hey!", 1699681722, true);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,," +
                "Hey!,1699681722,true", message.toCSVFormat());

        message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "Hey!", "", 1699681722, false);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,Hey!," +
                ",1699681722,false", message.toCSVFormat());
    }

    @Test
    public void testToCSVFormatWithRequesterEmail() {
        Message message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "Hey!", "Hey!", 1699681722, false);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,Hey!," +
                "1699681722,false", message.toCSVFormat("test-sender" +
                "@purdue.edu"));

        message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "Hey!", "Hey!", 1699681722, true);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,Hey!," +
                "1699681722,true", message.toCSVFormat("test-sender" +
                "@purdue.edu"));

        message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "", "Hey!", 1699681722, true);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,," +
                "1699681722,true", message.toCSVFormat("test-sender" +
                "@purdue.edu"));

        message = new Message("test-sender@purdue.edu", "test" +
                "-receiver@purdue.edu", "Hey!", "", 1699681722, false);
        assertEquals("test-sender@purdue.edu,test-receiver@purdue.edu,Hey!," +
                "1699681722,false", message.toCSVFormat("test-sender" +
                "@purdue.edu"));
    }
}
