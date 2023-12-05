package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.MessageLog;
import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.Socket;

public class ListStoresCommand extends Thread {

    private RequestData requestData;

    private ObjectOutputStream oos;


    public ListStoresCommand(RequestData requestData, ObjectOutputStream oos) {
        this.requestData = requestData;
        this.oos = oos;
    }

    @Override
    public void run() {
        try {
//            Thread.sleep(1000);

//            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            System.out.println("Command started");
            oos.writeObject(MessageLog.getInstance().getAllStores());
            oos.flush();
            System.out.println("Command Completed");
//            oos.close();

//            PrintWriter writer = new PrintWriter(socket.getOutputStream());
//            writer.println(MessageLog.getInstance().getAllStores().toString());
//            writer.println();
//            writer.flush();
//            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
