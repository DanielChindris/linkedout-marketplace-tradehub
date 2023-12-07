package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;

public class ImportMessageCommand extends Thread {
    private RequestData requestData;
    private ObjectOutputStream oos;

    public ImportMessageCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if (MessageLog.getInstance().importMessages(requestData.getFilename())) {
                oos.writeObject("Message Log successfully imported!");
            } else {
                oos.writeObject("Failed to import Message Log!");
            }
            oos.flush();
            System.out.println("Command Completed");
        } catch (Exception e) {
            try {
                oos.writeObject("Failed to import Message Log!");
                oos.flush();
            } catch (IOException ex) {
                e.printStackTrace();
            }
        }

    }
}
