package edu.Purdue.CS180.Gr2;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = null;
        Socket socket = null;

        try {
            serverSocket = new ServerSocket(2023);
        } catch (IOException e) {

        }
        while (true) {
            try {
                socket = serverSocket.accept();
            } catch (IOException e) {
            }
            // new thread for a client
            new ServerThread(socket).start();
        }
    }
}
