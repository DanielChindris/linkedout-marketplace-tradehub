package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.PrintWriter;

public class EditMessageCommand extends Thread{
    private RequestData requestData;
    private PrintWriter pw;
    public EditMessageCommand(RequestData requestData, PrintWriter pw) {
        this.requestData = requestData;
        this.pw = pw;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if (MessageLog.getInstance().editMessage(requestData.getOldMessage(), requestData.getNewMessage(),
                                                     requestData.getEmail(), requestData.getRecipient().getEmail())){
                pw.write("Message successfully editted!");
            } else{
                pw.write("Failed to edit message!");
            }
            pw.flush();
            System.out.println("Command Completed");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
