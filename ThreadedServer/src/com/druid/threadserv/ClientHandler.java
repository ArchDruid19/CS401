package com.druid.threadserv;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class ClientHandler extends Thread {
    Socket clientSock;
    List<String> totalEvens;
    String serverSendStr;

    // Initalize with clients socket
    public ClientHandler(Socket clientSock, List<String> results, String serverSendStr) {
        this.clientSock = clientSock;
        this.totalEvens = results;
        this.serverSendStr = serverSendStr;
    }

    // Method that runs on the thread we create
    @Override
    public void run() {
        try {
            PrintWriter out = new PrintWriter(clientSock.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSock.getInputStream()));

            out.println(this.serverSendStr);

            String clientResponse = in.readLine();
            this.totalEvens.add(clientResponse);

            System.out.println("Found " + clientResponse + " even numbers");

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
