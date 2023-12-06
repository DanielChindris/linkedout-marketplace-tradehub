package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.ObjectOutputStream;

public class VerifyPasswordCommand extends Thread{

    private RequestData requestData;
    private ObjectOutputStream oos;

    public VerifyPasswordCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            if (requestData.getPassword().contains(" ") || requestData.getPassword().contains(",")) {
                oos.writeObject("Error: Spaces and/or commas are not permitted for password creation");
            } else if (requestData.getPassword().length() < 3) {
                oos.writeObject("Error: Password is Too Short");
            } else if (requestData.getPassword().length() > 14) {
                oos.writeObject("Error: Password is Too Long");
            } else {
                oos.writeObject("Success: Password validated");
            }
            oos.flush();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
