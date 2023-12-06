package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.PrintWriter;

public class DeleteMessageCommand extends Thread {
    private RequestData requestData;
    private PrintWriter pw;

    public DeleteMessageCommand(RequestData requestData, PrintWriter pw) {
        this.requestData = requestData;
        this.pw = pw;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if (MessageLog.getInstance().deleteMessage(requestData.getMessage(), requestData.getEmail(),
                                                       requestData.getRecipient().getEmail())) {
                pw.write("Message successfully deleted!");
            } else {
                pw.write("Failed to delete message!");
            }
            pw.flush();
            System.out.println("Command Completed");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
