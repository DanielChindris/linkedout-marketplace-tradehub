package edu.Purdue.CS180.Gr2.commands;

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
        ArrayList<String> contentsOfCSV = new ArrayList<>();
        boolean invalidEmail = false;
        try {
            try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                try (BufferedReader ecr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                    String l;
                    while ((l = ecr.readLine()) != null) {
                        String[] accountEmail = l.split(",");
                        if (accountEmail[0].equals(requestData.getNewEmail())) {
                            oos.writeObject("Error: Email already in use");
                            invalidEmail = true;
                            break;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (!invalidEmail) {
                    String next;
                    while ((next = acr.readLine()) != null) {
                        String[] accountInfo = next.split(",");
                        for (int i = 0; i < accountInfo.length; i++) {
                            if (accountInfo[i].equals(requestData.getEmail())) {
                                //File f = new File("Accounts.csv");
                                contentsOfCSV.add(requestData.getNewEmail());

                            } else {
                                contentsOfCSV.add(accountInfo[i]);
                            }
                        }
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            try (FileWriter pw = new FileWriter(new File("data/Accounts.csv"))) {
                for (int i = 0; i < contentsOfCSV.size(); i++) {
                    if (contentsOfCSV.get(i).contains(";") || contentsOfCSV.get(i).contains("-")) {
                        pw.write(contentsOfCSV.get(i));
                        pw.write("\n");
                    } else {
                        pw.write(contentsOfCSV.get(i) + ",");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!invalidEmail)
                oos.writeObject("Success: Email Successfully changed");
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
