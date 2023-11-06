public class Message {
    //fields
    private String message;
    private String username;

    //constructor
    public Message(String message, String username) {
        this.message = message;
        this.username = username;
    }

    //methods

    public String getMessage() {
        return message;
    }

    public String getUsername() {
        return username;
    }

    public String toString() {
        return this.username + ": " + this.message;
    }
}
