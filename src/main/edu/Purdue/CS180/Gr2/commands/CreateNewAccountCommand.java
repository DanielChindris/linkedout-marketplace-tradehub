package edu.Purdue.CS180.Gr2.commands;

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
            if (requestData.getType().equals("Customer")) {
                Account newCustomer = new Customer(requestData.getEmail(), requestData.getPassword());
                newCustomer.storeAccountDetails();
                oos.writeObject("Success: New Customer Account successfully created");
            } else if (requestData.getType().equals("Seller")) {
                Account newSeller = new Seller(requestData.getEmail(), requestData.getPassword());
                newSeller.storeAccountDetails();
                oos.writeObject("Success: New Seller Account successfully created");
            } else {
                oos.writeObject("Error: Account Creation failed");
            }
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
