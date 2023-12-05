package edu.Purdue.CS180.Gr2.commands;

import edu.Purdue.CS180.Gr2.data.RequestData;

import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.Socket;

public class TestCommand implements Runnable {

    private Socket socket;
    private RequestData requestData;

    private ObjectOutputStream oos;


    public TestCommand(Socket socket, RequestData requestData, ObjectOutputStream oos) {
        this.socket = socket;
        this.requestData = requestData;
        this.oos = oos;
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
