package edu.Purdue.CS180.Gr2;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = null;
        Socket socket = null;

        try {
            serverSocket = new ServerSocket(2023);
        } catch (IOException e) {

        }
        while (true) {
            try {
                socket = serverSocket.accept();
            } catch (IOException e) {
            }
            // new thread for a client
            new ServerThread(socket).start();
        }

//        try {
//            //TODO what does this do?
////            edu.Purdue.CS180.Gr2.MessageLog.getInstance(); //not sure
// where this goes or how many times I need to call this
//            ServerSocket serverSocket = new ServerSocket(4242, 6);
//            while (true) {
//                Socket socket = serverSocket.accept();
//                ObjectOutputStream oos = new ObjectOutputStream(socket
//                .getOutputStream());
//                ObjectInputStream in = new ObjectInputStream(socket
//                .getInputStream());
//
//                PrintWriter writer = new PrintWriter(socket.getOutputStream
//                ());
//                //TODO: for send message it returns a string so i'm using
//                 printWriter to accept the string
//
////                PrintWriter writer = new PrintWriter(socket
// .getOutputStream());
////                String request = "";
//                RequestData clientRequest = (RequestData) in.readObject();
//                Runnable worker = null;
//                switch (clientRequest.getCommandType()) {
//                    case "ValidateEmail": // clientRequest(email) returns
//                    String Confirmation
//                        worker = new VerifyEmailCommand(clientRequest, oos);
//                        break;
//                    case "ValidatePassword": //clientRequest(password)
//                    returns String Confirmation
//                        worker = new VerifyPasswordCommand(clientRequest,
//                        oos);
//                        break;
//                    case "CreateNewAccount": //clientRequest(email,
//                    password, type) returns String Confirmation
//                        worker = new CreateNewAccountCommand(clientRequest,
//                        oos);
//                        break;
//                    case "LogIn": //clientRequest(email, password) returns
//                    String Confirmation with Account Type
//                        worker = new LogInCommand(clientRequest, oos);
//                        break;
//                    case "ChangeEmail": // Please verify newEmail first
//                    clientRequest(email, newEmail)
//                        // returns String Confirmation
//                        worker = new ChangeEmailCommand(clientRequest, oos);
//                        break;
//                    case "ChangePassword": //Please verify newPassword
//                    first clientRequest(email, password, newPassword)
//                        // returns String Confirmation
//                        worker = new ChangePasswordCommand(clientRequest,
//                        oos);
//                        break;
//                    case "DeleteAccount": // clientRequest(email, password,
//                    type) returns String Confirmation
//                        worker = new DeleteAccountCommand(clientRequest, oos);
//                        break;
//                    case "SendMessageCommand":
//                        //TODO: send message to store
//                        //TODO: I made it return a string containing if it
//                         was completed
//                        //should I create the print writer in the command
//                        class instead of here in the server
//                        worker = new SendMessageCommand(clientRequest, oos);
//                        break;
//                    case "DeleteMessage":
//                        //TODO: send message to store
//                        ///TODO: I made it return a string containing if it
//                         was completed
//                        worker = new SendMessageCommand(clientRequest, oos);
//                        break;
//                    case "EditMessage":
//                        worker = new SendMessageCommand(clientRequest, oos);
//                        break;
//                    case "ImportMessages":
//                        worker = new ImportMessageCommand(clientRequest,oos);
//                        break;
//                    case "ExportMessages":
//                        worker = new ExportMessagesCommand(clientRequest,oos);
//                        break;
//                    case "GetStats":
//                        worker = new GetStatsCommand(clientRequest,oos);
//                        break;
//                    case "SortDashboard":
//                        worker = new SortDashboardCommand(clientRequest,oos);
//                        break;
//                }
//                //TODO: move this to a run method
//                if (worker != null) {
////                    worker.start();
//                    new Thread(worker).start();
//                }
////                writer.println("Confirmed");
////                writer.println();
////                writer.flush();
////                writer.close();
////                in.close();
//            }
//        } catch (Exception e) {
//        }


    }
}
