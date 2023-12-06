package edu.Purdue.CS180.Gr2.commands;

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
        try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {

            boolean emailNotFound = true;
            String userType = "";
            String line;
            while ((line = acr.readLine()) != null) {
                String[] accountElements = line.split(",");
                if (accountElements[0].equals(requestData.getEmail())) {
                    emailNotFound = false;
                    boolean correctPassword = false;
                    while (!correctPassword) {
                        if (requestData.getPassword().equals(accountElements[1])) {
                            if (accountElements[2].equals("Customer")) {
                                userType = "Customer";
                            } else if (accountElements[2].equals("Seller")) {
                                userType = "Seller";
                            }
                            System.out.println("Welcome \"" + accountElements[0] + "\"!");
                            oos.writeObject("Success: " + userType + " Account Logged In");
                            break;
                        } else {
                            oos.writeObject("Error: Incorrect Password");
                        }
                    }
                    break;
                }
            }
            if (emailNotFound) {
                oos.writeObject("Error: Email Not Found");
            }
            oos.flush();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
