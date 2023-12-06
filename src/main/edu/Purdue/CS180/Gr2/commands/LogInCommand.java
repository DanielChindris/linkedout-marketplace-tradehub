package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.AccountsManager;
import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.*;

public class LogInCommand extends Thread {

    private RequestData requestData;
    private ObjectOutputStream oos;

    public LogInCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            oos.writeObject(AccountsManager.getInstance().logIn(requestData));
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
