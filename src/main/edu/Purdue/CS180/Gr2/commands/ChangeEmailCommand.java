package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.AccountsManager;
import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.*;
import java.util.ArrayList;

public class ChangeEmailCommand extends Thread {

    private RequestData requestData;
    private ObjectOutputStream oos;

    public ChangeEmailCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            oos.writeObject(AccountsManager.getInstance().changeEmail(requestData));
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
