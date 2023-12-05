package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.PrintWriter;
import java.net.Socket;

public class SearchSellerCommand extends Thread {

    private Socket socket;
    private RequestData requestData;


    public SearchSellerCommand(Socket socket, RequestData requestData) {
        this.socket = socket;
        this.requestData = requestData;
    }

    @Override
    public void run() {
        try {
//            Thread.sleep(1000);
            PrintWriter writer = new PrintWriter(socket.getOutputStream());
            writer.println("Confirmed");
            writer.println();
            writer.flush();
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
