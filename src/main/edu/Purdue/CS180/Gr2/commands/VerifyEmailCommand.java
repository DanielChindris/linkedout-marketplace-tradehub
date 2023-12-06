package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.AccountsManager;
import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.ObjectOutputStream;

public class VerifyEmailCommand extends Thread{

    private RequestData requestData;
    private ObjectOutputStream oos;

    public VerifyEmailCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            oos.writeObject(AccountsManager.getInstance().verifyEmail(requestData));
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
