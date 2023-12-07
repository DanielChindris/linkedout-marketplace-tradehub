package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.AccountsManager;
import edu.Purdue.CS180.Gr2.data.Account;
import edu.Purdue.CS180.Gr2.data.Customer;
import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.data.Seller;

import java.io.ObjectOutputStream;

public class CreateNewAccountCommand extends Thread {

    private RequestData requestData;
    private ObjectOutputStream oos;

    public CreateNewAccountCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            oos.writeObject(AccountsManager.getInstance().createNewAccount(requestData));
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
