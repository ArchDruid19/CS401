import java.io.File;
import java.io.FileNotFoundException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// The server will split the data into chunks, and each chunk will be sent to a client
// The client will then use merge sort to sort the chunk given to it, and then send it back
// to the server
// The server will then recombine the pieces into a final sorted list 
public class ThreadedServer {
    static List<String> numsToMergeSort = new ArrayList<>();
    static List<Thread> clientThreads = new ArrayList<>();

    public static void main(String[] args) {
        ServerSocket servSock = null;

        try {
            servSock = new ServerSocket(12456);

            while (true) {
                Socket conSock = servSock.accept();
                System.out.println(String.format("Accepted Connection From [%s:%s]",
                        conSock.getInetAddress().getHostAddress(), conSock.getPort()));

                ClientHandler ch = new ClientHandler(conSock);
                Thread chThread = new Thread(ch);

                clientThreads.add(chThread);
                chThread.start();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static String[] readFileToArray(String fileName) throws FileNotFoundException {
        Scanner fileScn = new Scanner(new File(fileName));
        String line = fileScn.nextLine();
        fileScn.close();
        return line.split(":");
    }

}
