package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.ObjectOutputStream;
import java.io.PrintWriter;

public class EditMessageCommand extends Thread{
    private RequestData requestData;
    private ObjectOutputStream oos;
    public EditMessageCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if (MessageLog.getInstance().editMessage(requestData.getOldMessage(), requestData.getNewMessage(),
                                                     requestData.getEmail(), requestData.getRecipient().getEmail())){
                oos.writeObject("Message successfully editted!");
            } else{
                oos.writeObject("Failed to edit message!");
            }
            oos.flush();
            System.out.println("Command Completed");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
