package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ServerThread extends Thread {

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
                    case "ValidateEmail": // clientRequest(email) returns String Confirmation
//                        worker = new VerifyEmailCommand(clientRequest, oos);
                        break;
                    case "ValidatePassword": //clientRequest(password) returns String Confirmation
//                        worker = new VerifyPasswordCommand(clientRequest, oos);
                        break;
                    case "CreateNewAccount": //clientRequest(email, password, type) returns String Confirmation
//                        worker = new CreateNewAccountCommand(clientRequest, oos);
                        break;
                    case "LogIn": //clientRequest(email, password) returns String Confirmation with Account Type
//                        worker = new LogInCommand(clientRequest, oos);
                        break;
                    case "ChangeEmail": // Please verify newEmail first clientRequest(email, newEmail)
                        // returns String Confirmation
//                        worker = new ChangeEmailCommand(clientRequest, oos);
                        break;
                    case "ChangePassword": //Please verify newPassword first clientRequest(email, password, newPassword)
                        // returns String Confirmation
//                        worker = new ChangePasswordCommand(clientRequest, oos);
                        break;
                    case "DeleteAccount": // clientRequest(email, password, type) returns String Confirmation
//                        worker = new DeleteAccountCommand(clientRequest, oos);
                        break;
                    case "SendMessageCommand":
                        //should I create the print writer in the command class instead of here in the server
//                        worker = new SendMessageCommand(clientRequest, oos);
                        break;
                    case "DeleteMessage":
//                        worker = new SendMessageCommand(clientRequest, oos);
                        break;
                    case "EditMessage":
//                        worker = new SendMessageCommand(clientRequest, oos);
                        break;
                    case "ImportMessages":
//                        worker = new ImportMessageCommand(clientRequest,oos);
                        break;
                    case "ExportMessages":
//                        worker = new ExportMessagesCommand(clientRequest,oos);
                        break;
                    case "GetStats":
//                        worker = new GetStatsCommand(clientRequest,oos);
                        break;
                    case "SortDashboard":
//                        worker = new SortDashboardCommand(clientRequest,oos);
                        break;
                }

            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }
}
