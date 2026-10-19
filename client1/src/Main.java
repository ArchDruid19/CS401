import java.io.File;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        DatagramPacket clientPacket = null;
        InetAddress serverIP = InetAddress.getLocalHost();
        byte[] buffer = null;
        Scanner usrInputScn = new Scanner(System.in);

        File dataFile = new File("data.txt");
        Scanner fileRead = new Scanner(dataFile);
        ArrayList<String> dataFileValues = new ArrayList<>();

        while (fileRead.hasNextLine()) {
            String dataValue = "0001" + fileRead.nextLine();
            dataFileValues.add(dataValue);

            buffer = dataValue.getBytes();
            clientPacket = new DatagramPacket(buffer, buffer.length, serverIP, 6556);
            clientSocket.send(clientPacket);
        }

        fileRead.close();

        while (true) {
            String usrInput = usrInputScn.nextLine();

            buffer = usrInput.getBytes();

            clientPacket = new DatagramPacket(buffer, buffer.length, serverIP, 6556);
            clientSocket.send(clientPacket);

            if (usrInput.equals("QUIT")) {
                break;
            }
        }

        usrInputScn.close();
        clientSocket.close();
    }
}
