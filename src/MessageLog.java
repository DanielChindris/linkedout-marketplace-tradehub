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
}
