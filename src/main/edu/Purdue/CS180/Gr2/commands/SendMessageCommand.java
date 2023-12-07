package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.MessageLog;

import java.io.ObjectOutputStream;
import java.io.PrintWriter;

public class SendMessageCommand extends Thread {
    //TODO: do I need to put anything besides this here?
    private RequestData requestData;
    private ObjectOutputStream oos;


    public SendMessageCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
           System.out.println("Command started");
           if(requestData.getStore() != null) {
               oos.writeObject(MessageLog.getInstance().sendMessage(requestData.getMessage(), requestData.getCustomer(),
                                                             requestData.getSeller(), requestData.getStore()));
           }
           else{
               //TODO: might not need if statements if overloading comes into play:
               // param= string message, Seller, Customer vs
               // string message, Customer, Seller
               if(requestData.getType().equalsIgnoreCase("customer")) {
                   oos.writeObject(MessageLog.getInstance().sendMessage(requestData.getMessage(), requestData.getCustomer(),
                                                                 requestData.getSeller()));
               }
               if(requestData.getType().equalsIgnoreCase("seller")) {
                   oos.writeObject(MessageLog.getInstance().sendMessage(requestData.getMessage(),requestData.getSeller(),
                                                                 requestData.getCustomer()));
               }
           }
            oos.flush();
           System.out.println("Command Completed");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
