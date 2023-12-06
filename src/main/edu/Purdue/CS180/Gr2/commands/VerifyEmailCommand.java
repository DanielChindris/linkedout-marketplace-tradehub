package edu.Purdue.CS180.Gr2.commands;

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
        try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
            if (requestData.getEmail().contains(" ") || requestData.getEmail().contains(",")) {
                oos.writeObject("Error: Spaces and/or commas are not permitted for email creation");
            } else {
                String line;
                boolean invalidEmail = false;
                while ((line = acr.readLine()) != null) {
                    String[] accountEmail = line.split(",");
                    if (accountEmail[0].equals(requestData.getEmail())) {
                        oos.writeObject("Error: Email already in use!");
                        invalidEmail = true;
                        break;
                    }
                }
                if (!invalidEmail) {
                    oos.writeObject("Success: Valid Email");
                }
            }
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
