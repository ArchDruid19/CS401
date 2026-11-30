package com.druid.threadserv;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ThreadedServer {
    public static void main(String[] args) {
        ServerSocket servSock = null;
        // Create a thread safe data structure the server can put data into
        // for each Client connected
        List<String> totalEvens = Collections.synchronizedList(new ArrayList<>());

        // List to hold all current clients doing calculations
        List<ClientHandler> handlers = new ArrayList<>();

        try {
            // Create new server socket
            servSock = new ServerSocket(45607);

            // Divide up the numbers based on the number of clients we want to do
            // calculations
            NumsSplitter splitter = new NumsSplitter("numbers.txt", 2);
            String[] splitStrings = splitter.splitStrings;

            for (int i = 0; i < splitStrings.length; i++) {
                // Thread blocking operation; stuck here until
                // a client connects
                Socket clientSock = servSock.accept();

                System.out.println("Accepted connection from: " + clientSock.getInetAddress().getHostAddress() + ":"
                        + clientSock.getPort());

                ClientHandler clientHandle = new ClientHandler(clientSock, totalEvens, splitStrings[i]);
                handlers.add(clientHandle);
                clientHandle.start();
            }

            // Wait for ALL clients to put their results in totalEvens before adding them
            // all up
            for (ClientHandler ch : handlers) {
                ch.join();
            }

            // Add up results
            int eventTotal = 0;
            synchronized (totalEvens) {
                for (String i : totalEvens) {
                    eventTotal += Integer.parseInt(i);
                }
            }

            System.out.println("Total Evens: " + eventTotal);
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } catch (InterruptedException ie1) {
            ie1.printStackTrace();
        } finally {
            try {
                servSock.close();
            } catch (IOException ioe2) {
                ioe2.printStackTrace();
            }
        }
    }
}
