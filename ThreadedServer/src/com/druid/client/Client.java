package com.druid.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Socket clientSocket = null;
        BufferedReader clientIn = null;
        PrintWriter clientOut = null;
        Scanner inputScn = null;
        try {
            clientSocket = new Socket("localhost", 45607);
            clientIn = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            clientOut = new PrintWriter(clientSocket.getOutputStream(), true);
            inputScn = new Scanner(System.in);

            String sentNums = clientIn.readLine();
            // System.out.println(sentNums);

            int evenCount = getEvenCount(sentNums);
            clientOut.println(evenCount);

            clientOut.println("E");

        } catch (UnknownHostException uhe) {
            uhe.printStackTrace();
        } catch (IOException ieo) {
            ieo.printStackTrace();
        } finally {
            try {
                inputScn.close();
                clientOut.close();
                clientSocket.close();
            } catch (IOException ioe) {
                ioe.printStackTrace();
            }
        }
    }

    private static int getEvenCount(String nums) {
        String[] splitNums = nums.split(" ");
        int evenCount = 0;
        for (int i = 0; i < splitNums.length; i++) {
            int tmpInt = Integer.parseInt(splitNums[i]);
            // System.out.println(tmpInt);
            if (tmpInt % 2 == 0) {
                evenCount++;
            }
        }
        return evenCount;
    }
}
