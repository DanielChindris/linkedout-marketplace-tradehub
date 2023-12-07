package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
public class GetStatsCommand extends Thread{
    private RequestData requestData;
    private ObjectOutputStream oos;

    public GetStatsCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if(requestData.getType().equalsIgnoreCase("Customer")) {
                oos.writeObject(MessageLog.getInstance().getStats(requestData.getCustomer()));
                System.out.println(("Statistics successfully acquired for the Customer!"));
                oos.flush();
            }
            if(requestData.getType().equalsIgnoreCase("Seller")) {
                oos.writeObject(MessageLog.getInstance().getStats(requestData.getSeller()));
                System.out.println("Statistics successfully acquired for the Seller!");
                oos.flush();
            }
            System.out.println("Command Completed");
        } catch (Exception e) {
            try {
                oos.writeObject("Failed to get statistics!");
                oos.flush();
            } catch (IOException ex) {
                e.printStackTrace();
            }
        }

    }
}
