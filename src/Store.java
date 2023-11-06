public class Store {
    private final String name;
    private final Seller seller;
    private MessageLog[] messageLog;

    public Store(String name, Seller seller) {
        this.name = name;
        this.seller = seller;
    }

    public String getName() {
        return name;
    }

    public Seller getSeller() {
        return seller;
    }

    public MessageLog[] getMessageLog() {
        return messageLog;
    }
}
