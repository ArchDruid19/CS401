import java.io.File;
import java.io.PrintWriter;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Main {
    public static void main(String[] args) throws Exception {
        int portNumber = 6556;
        DatagramSocket serverSocket = new DatagramSocket(portNumber);
        byte[] receive = new byte[65535];
        DatagramPacket receivePacket = null;
        String convertData = "";

        File rFile = new File("data.txt");
        PrintWriter pWrite = new PrintWriter(rFile);

        while (true) {
            // UDP is 'connectionless,' so we don't
            // wait for a connection to occur like a TCP
            // server; we simply receive a packet whenever one is
            // sent

            // DatagramPacket to get data
            receivePacket = new DatagramPacket(receive, receive.length);

            // Wait for data from client and put received data in buffer
            serverSocket.receive(receivePacket);

            // Convert the received bytes into a string
            convertData = new String(receivePacket.getData(), 0, receivePacket.getLength());

            System.out.println(convertData);

            String code = convertData.substring(0, 5);

            if (code.length() >= 4) {
                if (code.equals("0001")) {
                    pWrite.println(convertData);
                }

            }

            // Clear the buffer
            receive = new byte[65535];

            if (convertData.equals("QUIT")) {
                break;
            }
        }
        pWrite.close();
        serverSocket.close();
    }
}
