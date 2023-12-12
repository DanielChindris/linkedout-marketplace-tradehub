package edu.Purdue.CS180.Gr2;

import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
//CURRENT VERSION
public class ServerThread extends Thread {

    private static final String EMAIL_PATTERN = "^[a-zA-Z0-9" +
            "._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
    protected Socket socket;

    public ServerThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        ObjectOutputStream oos;
        ObjectInputStream ois;
        try {
            oos = new ObjectOutputStream(socket.getOutputStream());
            ois = new ObjectInputStream(socket.getInputStream());

        } catch (IOException e) {
//            throw new RuntimeException(e);
            return;
        }
        while (true) {
            try {
                RequestData clientRequest = (RequestData) ois.readObject();
                switch (clientRequest.getCommandType()) {
                    case "ValidateEmail": // clientRequest(email) returns
                        // String Confirmation
//                        worker = new VerifyEmailCommand(clientRequest, oos);
                        if (clientRequest.getEmail() != null) {
                            Pattern pattern = Pattern.compile(EMAIL_PATTERN);
                            Matcher matcher =
                                    pattern.matcher(clientRequest.getEmail());

                            if (clientRequest.getEmail().length() < 3) {
                                writeObject(oos, "Error: Email is Too Short");
                            } else if (clientRequest.getEmail().length() > 20) {
                                writeObject(oos, "Error: Email is Too Long");
                            /*} else if (!matcher.matches()) {
                                writeObject(oos, "Error: Email is Valid");

                             */
                            } else {
                                validateEmail(oos, clientRequest);
                            }
                        } else writeObject(oos, "Error: Email data missing");
                        break;
                    case "ValidatePassword": //clientRequest(password)
                        // returns String Confirmation
//                        worker = new VerifyPasswordCommand(clientRequest,
//                        oos);
                        if (clientRequest.getPassword() != null)
                            validatePassword(oos, clientRequest);
                        else writeObject(oos, "Error: Password data missing");
                        break;
                    case "CreateNewAccount": //clientRequest(email, password,
                        // type) returns String Confirmation
//                        worker = new CreateNewAccountCommand(clientRequest,
//                        oos);
                        if (clientRequest.getEmail() == null) {
                            writeObject(oos, "Error: Email data missing");
                        } else if (clientRequest.getPassword() == null) {
                            writeObject(oos, "Error: Password data missing");
                        } else if (clientRequest.getType() == null) {
                            writeObject(oos, "Error: Type data missing");
                        } else {
                            createNewAccount(oos, clientRequest);
                        }
                        break;
                    case "LogIn": //clientRequest(email, password) returns
                        // String Confirmation with Account Type
//                        worker = new LogInCommand(clientRequest, oos);
                        if (clientRequest.getEmail() == null) {
                            writeObject(oos, "Error: Email data missing");
                        } else if (clientRequest.getPassword() == null) {
                            writeObject(oos, "Error: Password data missing");
                        } else if (clientRequest.getType() == null) {
                            writeObject(oos, "Error: Type data missing");
                        } else {
                            logIn(oos, clientRequest);
                        }
                        break;
                    case "ChangeEmail": // Please verify newEmail first
                        // clientRequest(email, newEmail)
                        // returns String Confirmation
//                        worker = new ChangeEmailCommand(clientRequest, oos);
                        if (clientRequest.getEmail() == null) {
                            writeObject(oos, "Error: Email data missing");
                        } else if (clientRequest.getNewEmail() == null) {
                            writeObject(oos, "Error: NewEmail data missing");
                        } else {
                            changeEmail(oos, clientRequest);
                        }
                        break;
                    case "ChangePassword": //Please verify newPassword first
                        // clientRequest(email, password, newPassword)
                        // returns String Confirmation
//                        worker = new ChangePasswordCommand(clientRequest,
//                        oos);
                        if (clientRequest.getPassword() == null) {
                            writeObject(oos, "Error: Password data missing");
                        } else if (clientRequest.getNewPassword() == null) {
                            writeObject(oos, "Error: NewPassword data missing");
                        } else {
                            changePassword(oos, clientRequest);
                        }
                        break;
                    case "DeleteAccount": // clientRequest(email, password,
                        // type) returns String Confirmation
//                        worker = new DeleteAccountCommand(clientRequest, oos);
                        if (clientRequest.getEmail() == null) {
                            writeObject(oos, "Error: Email data missing");
                        } else if (clientRequest.getPassword() == null) {
                            writeObject(oos, "Error: Password data missing");
                        } else if (clientRequest.getType() == null) {
                            writeObject(oos, "Error: Type data missing");
                        } else {
                            deleteAccount(oos, clientRequest);
                        }
                        break;
                    case "SendMessageCommand":
                        //should I create the print writer in the command
                        // class instead of here in the server
//                        worker = new SendMessageCommand(clientRequest, oos);
                        if (clientRequest.getMessage() == null) {
                            writeObject(oos, "Error: Message data missing");
                        } else if (clientRequest.getCustomer() == null) {
                            writeObject(oos, "Error: Customer data missing");
                        } else if (clientRequest.getSeller() == null) {
                            writeObject(oos, "Error: Seller data missing");
                        } else {
                            sendMessage(oos, clientRequest);
                        }
                        break;
                    case "DeleteMessage":
//                        worker = new SendMessageCommand(clientRequest, oos);
                        if (clientRequest.getMessage() == null) {
                            writeObject(oos, "Error: Message data missing");
                        } else if (clientRequest.getEmail1() == null) {
                            writeObject(oos, "Error: Email1 data missing");
                        } else if (clientRequest.getEmail2() == null) {
                            writeObject(oos, "Error: Email2 data missing");
                        } else {
                            deleteMessage(oos, clientRequest);
                        }
                        break;
                    case "EditMessage":
//                        worker = new SendMessageCommand(clientRequest, oos);
                        if (clientRequest.getOldMessage() == null) {
                            writeObject(oos, "Error: OldMessage data missing");
                        } else if (clientRequest.getNewMessage() == null || clientRequest.getNewMessage().isEmpty()) {
                            writeObject(oos, "Error: NewMessage data missing");
                        } else if (clientRequest.getEmail1() == null) {
                            writeObject(oos, "Error: Email1 data missing");
                        } else if (clientRequest.getEmail2() == null) {
                            writeObject(oos, "Error: Email2 data missing");
                        } else {
                            editMessage(oos, clientRequest);
                        }
                        break;
                    case "ImportMessages":
//                        worker = new ImportMessageCommand(clientRequest,oos);
                        if (clientRequest.getFilename() == null) {
                            writeObject(oos, "Error: Filename data missing");
                        } else {
                            importMessages(oos, clientRequest);
                        }
                        break;
                    case "ExportMessages":
//                        worker = new ExportMessagesCommand(clientRequest,oos);
                        if (clientRequest.getEmail() == null) {
                            writeObject(oos, "Error: Email data missing");
                        } else if (clientRequest.getRecipient() == null) {
                            writeObject(oos, "Error: Recipient data missing");
                        } else {
                            exportMessages(oos, clientRequest);
                        }
                        break;
                    case "GetStats":
//                        worker = new GetStatsCommand(clientRequest,oos);
                        if (clientRequest.getType() == null) {
                            writeObject(oos, "Error: Type data missing");
                        } else if (clientRequest.getSeller() == null && clientRequest.getCustomer() == null) {
                            writeObject(oos, "Error: Customer or Seller data "
                                    + "missing");
                        } else {
                            getStats(oos, clientRequest);
                        }
                        break;
                    case "SortDashboard":
//                        worker = new SortDashboardCommand(clientRequest,oos);
                        if (clientRequest.getType() == null) {
                            writeObject(oos, "Error: Type data missing");
                        } else if (clientRequest.getSeller() == null && clientRequest.getCustomer() == null) {
                            writeObject(oos, "Error: Customer or Seller data "
                                    + "missing");
                        } else {
                            sortDashboard(oos, clientRequest);
                        }
                        break;
                    case "getStores": //no need for a clientRequest here will
                        // return String Array of Stores
                        //If there are no stores, will return String Array of
                        // length 0
                        getStores(oos);
                        break;
                    case "getMessageLog": // clientRequest(Store/Recipient,
                        // CurrentUser) will return String[] of
                        // Messages According to the getMessages method of
                        // MessageLog
                        if (clientRequest.getEmail1() == null) {
                            writeObject(oos, "Error: Email data missing");
                        } else if (clientRequest.getEmail2() == null && clientRequest.getStore() == null) {
                            writeObject(oos, "Error: Store/Email Data missing");
                        } else {
                            getMessageLog(oos, clientRequest);
                        }
                        break;
                    case "createStore":
                        if (clientRequest.getSeller() == null) {
                            writeObject(oos, "Error: Seller data missing");
                        } else if (clientRequest.getStore() == null || clientRequest.getStore().isEmpty()) {
                            writeObject(oos, "Error: Store data missing");
                        } else {
                            createStore(oos, clientRequest);
                        }
                        break;
                    case "getCustomers":
                        getCustomers(oos);
                        break;
                    case "SearchForAccount":
                        if (clientRequest.getEmail() == null) {
                            writeObject(oos, "Error: Email data missing");
                        } else if (clientRequest.getType() == null) {
                            writeObject(oos, "Error: Type data missing");
                        } else {
                            searchForAccount(oos, clientRequest);
                        }
                        break;
                    case "GetSellerOfStore":
                        if (clientRequest.getStore() == null) {
                            writeObject(oos, "Error: Store data missing");
                        } else {
                            getSellerOfStore(oos, clientRequest);
                        }
                        break;
                }

            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    private void getSellerOfStore(ObjectOutputStream oos,
                                  RequestData requestData) {
        writeObject(oos,
                AccountsManager.getInstance().getSellerFromStore(requestData));
    }

    private void searchForAccount(ObjectOutputStream oos,
                                  RequestData requestData) {
        writeObject(oos,
                AccountsManager.getInstance().searchForAccount(requestData));
    }

    private void getCustomers(ObjectOutputStream oos) {
        writeObject(oos, AccountsManager.getInstance().getCustomers());
    }

    private void createStore(ObjectOutputStream oos, RequestData requestData) {
        writeObject(oos, AccountsManager.getInstance().addStore(requestData));
    }

    private void getMessageLog(ObjectOutputStream oos,
                               RequestData requestData) {
        if (requestData.getStore() != null) {
            String recipient =
                    AccountsManager.getInstance().getSellerFromStore(requestData);
            if (recipient == null) {
                writeObject(oos, "Error: No Seller Found Matching Store given");
            } else {
                writeObject(oos,
                        MessageLog.getInstance().getMessages(recipient,
                                requestData.getEmail2()));
            }
        } else {
            writeObject(oos,
                    MessageLog.getInstance().getMessages(requestData.getEmail1(), requestData.getEmail2()));
        }
    }

    private void getStores(ObjectOutputStream oos) {
        writeObject(oos, AccountsManager.getInstance().getStores());
    }

    private void sortDashboard(ObjectOutputStream oos,
                               RequestData requestData) {
        if (requestData.getType().equalsIgnoreCase("Customer")) {
            writeObject(oos,
                    MessageLog.getInstance().sortDashboard(requestData.getCustomer()));
        }
        if (requestData.getType().equalsIgnoreCase("Seller")) {
            writeObject(oos,
                    MessageLog.getInstance().sortDashboard(requestData.getSeller()));
        }
    }

    private void getStats(ObjectOutputStream oos, RequestData requestData) {
        if (requestData.getType().equalsIgnoreCase("Customer")) {
            writeObject(oos,
                    MessageLog.getInstance().getStats(requestData.getCustomer()));
        } else if (requestData.getType().equalsIgnoreCase("Seller")) {
            writeObject(oos,
                    MessageLog.getInstance().getStats(requestData.getSeller()));
        } else {
            writeObject(oos, "Error: Failed to get Stats");
        }
    }

    private void exportMessages(ObjectOutputStream oos,
                                RequestData requestData) {
        String filename =
                MessageLog.getInstance().exportMessages(requestData.getEmail(), requestData.getRecipient().getEmail());
        File f = new File(filename);
        if (f.exists() && !f.isDirectory())
            writeObject(oos,
                    "Message Log successfully exported! Filename: " + filename);
        else writeObject(oos, "Error: Message Log not exported");
    }

    private void importMessages(ObjectOutputStream oos,
                                RequestData requestData) {
        if (MessageLog.getInstance().importMessages(requestData.getFilename())) {
            writeObject(oos, "Success: Message Log successfully imported!");
        } else {
            writeObject(oos, "Error: Failed to import Message Log!");
        }
    }

    private void editMessage(ObjectOutputStream oos, RequestData requestData) {
        if (MessageLog.getInstance().editMessage(requestData.getOldMessage(),
                requestData.getNewMessage(), requestData.getEmail1(),
                requestData.getEmail2())) {
            writeObject(oos, "Success: Message successfully edited!");
        } else {
            writeObject(oos, "Error: Failed to edit message!");
        }
    }

    private void deleteMessage(ObjectOutputStream oos,
                               RequestData requestData) {
        if (MessageLog.getInstance().deleteMessage(requestData.getMessage(),
                requestData.getEmail1(), requestData.getEmail2())) {
            writeObject(oos, "Success: Message successfully deleted!");
        } else {
            writeObject(oos, "Error: Failed to delete message!");
        }
    }

    private void sendMessage(ObjectOutputStream oos, RequestData requestData) {
        if (requestData.getStore() != null) {
            writeObject(oos,
                    MessageLog.getInstance().sendMessage(requestData.getMessage(), requestData.getCustomer(), requestData.getSeller(), requestData.getStore()));
        } else {
            if (requestData.getType().equalsIgnoreCase("customer")) {
                writeObject(oos,
                        MessageLog.getInstance().sendMessage(requestData.getMessage(), requestData.getCustomer(), requestData.getSeller()));
            }
            if (requestData.getType().equalsIgnoreCase("seller")) {
                writeObject(oos,
                        MessageLog.getInstance().sendMessage(requestData.getMessage(), requestData.getSeller(), requestData.getCustomer()));
            }
        }
    }

    private void deleteAccount(ObjectOutputStream oos,
                               RequestData requestData) {
        writeObject(oos,
                AccountsManager.getInstance().deleteAccount(requestData));
    }

    private void changePassword(ObjectOutputStream oos,
                                RequestData requestData) {
        writeObject(oos,
                AccountsManager.getInstance().changePassword(requestData));
    }

    private void changeEmail(ObjectOutputStream oos, RequestData requestData) {
        writeObject(oos,
                AccountsManager.getInstance().changeEmail(requestData));
    }

    private void logIn(ObjectOutputStream oos, RequestData requestData) {
        writeObject(oos, AccountsManager.getInstance().logIn(requestData));
    }

    private void createNewAccount(ObjectOutputStream oos,
                                  RequestData requestData) {
        writeObject(oos,
                AccountsManager.getInstance().createNewAccount(requestData));
    }

    private void validatePassword(ObjectOutputStream oos,
                                  RequestData requestData) {
        if (requestData.getPassword().contains(" ") || requestData.getPassword().contains(",")) {
            writeObject(oos,
                    "Error: Spaces and/or commas are not permitted " + "for " +
                            "password creation");
        } else if (requestData.getPassword().length() < 3) {
            writeObject(oos, "Error: Password is Too Short");
        } else if (requestData.getPassword().length() > 14) {
            writeObject(oos, "Error: Password is Too Long");
        } else {
            writeObject(oos, "Success: Password validated");
        }
    }

    private void validateEmail(ObjectOutputStream oos,
                               RequestData requestData) {
        writeObject(oos,
                AccountsManager.getInstance().verifyEmail(requestData));
    }

    private void writeObject(ObjectOutputStream oos, Object data) {
        try {
            oos.writeObject(data);
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
