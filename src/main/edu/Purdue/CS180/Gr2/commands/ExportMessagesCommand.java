package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.MessageLog;
import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.IOException;
import java.io.ObjectOutputStream;

public class ExportMessagesCommand extends Thread {
    private final RequestData requestData;
    private final ObjectOutputStream oos;

    public ExportMessagesCommand(RequestData requestData,
                                 ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            String filename =
                    MessageLog.getInstance().exportMessages(requestData.getEmail(),
                            requestData.getRecipient().getEmail());
            oos.writeObject("Message Log successfully exported! Filename: " + filename);
            oos.flush();
            System.out.println("Command Completed");
        } catch (Exception e) {
            try {
                oos.writeObject("Failed to exported Message Log!");
                oos.flush();
            } catch (IOException ignored) {}
        }

    }
}
