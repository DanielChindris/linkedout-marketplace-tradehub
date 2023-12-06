package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.PrintWriter;
public class ExportMessagesCommand extends Thread{
    private RequestData requestData;
    private PrintWriter pw;

    public ExportMessagesCommand(RequestData requestData, PrintWriter pw) {
        this.requestData = requestData;
        this.pw = pw;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            MessageLog.getInstance().exportMessages(requestData.getEmail(),requestData.getRecipient().getEmail());
            pw.write("Message Log successfully exported!");
            pw.flush();
            System.out.println("Command Completed");
        } catch (Exception e) {
            pw.write("Failed to export Message Log!");
            pw.flush();
            e.printStackTrace();
        }

    }
}
