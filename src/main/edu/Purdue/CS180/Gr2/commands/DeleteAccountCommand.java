package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.*;
import java.util.ArrayList;

public class DeleteAccountCommand extends Thread {

    private RequestData requestData;
    private ObjectOutputStream oos;

    public DeleteAccountCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            ArrayList<String> contentsOfCSV = new ArrayList<>();
            try (BufferedReader acr = new BufferedReader(new FileReader("data/Accounts.csv"))) {
                String next;
                while ((next = acr.readLine()) != null) {
                    String[] accountInfo = next.split(",");
                    for (int i = 0; i < 4; i++) {
                        if (!(accountInfo[0].equals(requestData.getEmail()) &&
                                accountInfo[1].equals(requestData.getPassword()) &&
                                accountInfo[2].equals(requestData.getType()) &&
                                accountInfo[3].contains("-"))) {
                            contentsOfCSV.add(accountInfo[i]);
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
            oos.writeObject("Success: Account Successfully Deleted");
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
