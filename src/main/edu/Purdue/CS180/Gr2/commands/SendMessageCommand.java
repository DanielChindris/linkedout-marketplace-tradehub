package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.PrintWriter;

public class SendMessageCommand extends Thread {
    //TODO: do I need to put anything besides this here?
    private RequestData requestData;
    private PrintWriter pw;


    public SendMessageCommand(RequestData requestData, PrintWriter pw) {
        this.requestData = requestData;
        this.pw = pw;
    }

    @Override
    public void run() {
        try {
           System.out.println("Command started");
           if(requestData.getStore() != null) {
               pw.write(MessageLog.getInstance().sendMessage(requestData.getMessage(), requestData.getCustomer(),
                                                             requestData.getSeller(), requestData.getStore()));
           }
           else{
               //TODO: might not need if statements if overloading comes into play:
               // param= string message, Seller, Customer vs
               // string message, Customer, Seller
               if(requestData.getCommandType().equalsIgnoreCase("customer")) {
                   pw.write(MessageLog.getInstance().sendMessage(requestData.getMessage(), requestData.getCustomer(),
                                                                 requestData.getSeller()));
               }
               if(requestData.getCommandType().equalsIgnoreCase("seller")) {
                   pw.write(MessageLog.getInstance().sendMessage(requestData.getMessage(),requestData.getSeller(),
                                                                 requestData.getCustomer()));
               }
           }
           pw.flush();
           System.out.println("Command Completed");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
