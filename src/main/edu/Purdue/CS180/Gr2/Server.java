package edu.Purdue.CS180.Gr2;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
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
