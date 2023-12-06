package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.PrintWriter;

public class ImportMessageCommand extends Thread {
    private RequestData requestData;
    private PrintWriter pw;

    public ImportMessageCommand(RequestData requestData, PrintWriter pw) {
        this.requestData = requestData;
        this.pw = pw;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if (MessageLog.getInstance().importMessages(requestData.getFilename())) {
                pw.write("Message Log successfully imported!");
            } else {
                pw.write("Failed to import Message Log!");
            }
            pw.flush();
            System.out.println("Command Completed");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
