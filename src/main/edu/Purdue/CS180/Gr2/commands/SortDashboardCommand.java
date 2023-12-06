package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.PrintWriter;

public class SortDashboardCommand extends Thread{
    private RequestData requestData;
    private PrintWriter pw;

    public SortDashboardCommand(RequestData requestData, PrintWriter pw) {
        this.requestData = requestData;
        this.pw = pw;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if(requestData.getType().equalsIgnoreCase("Customer")) {
                pw.write(MessageLog.getInstance().sortDashboard(requestData.getCustomer()));
                System.out.println("Statistics successfully sorted for the Customer!");
                pw.flush();
            }
            if(requestData.getType().equalsIgnoreCase("Seller")) {
                pw.write(MessageLog.getInstance().sortDashboard(requestData.getSeller()));
                System.out.println("Statistics successfully sorted for the Seller!");
                pw.flush();
            }
            System.out.println("Command Completed");
        } catch (Exception e) {
            pw.write("Failed to get statistics!");
            pw.flush();
            e.printStackTrace();
        }

    }
}
