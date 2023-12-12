package edu.Purdue.CS180.Gr2;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
public class Message {
    private final String senderEmail;
    private final String receiverEmail;
    private final long timestamp;
    //fields
    private String senderView;
    private String receiverView;
    private boolean edited;

    public Message(String senderEmail, String receiverEmail,
                   String senderView, String receiverView, long timestamp,
                   Boolean edited) {
        this.senderView = senderView;
        this.receiverView = receiverView;
        this.senderEmail = senderEmail;
        this.receiverEmail = receiverEmail;
        this.timestamp = timestamp;
        this.edited = edited;
    }

    //methods

    public String getSenderView() {
        return senderView;
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public String getReceiverView() {
        return receiverView;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public boolean isEdited() {
        return edited;
    }

    public void editMessage(String newMessage) {
        this.senderView = newMessage;
        this.receiverView = newMessage;
        this.edited = true;
    }

    public String toCSVFormat(String requesterEmail) {
        String data = this.senderEmail + "," + this.receiverEmail + ",";

        if (requesterEmail.equals(senderEmail)) {
            data += this.senderView.replaceAll(",", "\u200E ");
        } else if (requesterEmail.equals(receiverEmail)) {
            data += this.receiverView.replaceAll(",", "\u200E ");
        }

        data += "," + this.timestamp + "," + this.edited;
        return data;
    }

    public String toCSVFormat() {
        return this.senderEmail + "," + this.receiverEmail + "," + this.senderView.replaceAll(",", "\u200E ") + "," + this.receiverView.replaceAll(",", "\u200E ") + "," + this.timestamp + "," + this.edited;
    }
}
