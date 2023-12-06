package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.PrintWriter;
public class GetStatsCommand extends Thread{
    private RequestData requestData;
    private PrintWriter pw;

    public GetStatsCommand(RequestData requestData, PrintWriter pw) {
        this.requestData = requestData;
        this.pw = pw;
    }

    @Override
    public void run() {
        try {
            System.out.println("Command started");
            if(requestData.getType().equalsIgnoreCase("Customer")) {
                pw.write(MessageLog.getInstance().getStats(requestData.getCustomer()));
                System.out.println(("Statistics successfully acquired for the Customer!"));
                pw.flush();
            }
            if(requestData.getType().equalsIgnoreCase("Seller")) {
                pw.write(MessageLog.getInstance().getStats(requestData.getSeller()));
                System.out.println("Statistics successfully acquired for the Seller!");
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
