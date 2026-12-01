import java.io.File;
import java.io.FileNotFoundException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

// The server will split the data into chunks, and each chunk will be sent to a client
// The client will then use merge sort to sort the chunk given to it, and then send it back
// to the server
// The server will then recombine the pieces into a final sorted list 
public class ThreadedServer {
    static List<String> numsToMerge = Collections.synchronizedList(new ArrayList<>());
    static List<Thread> clientThreads = new ArrayList<>();

    public static void main(String[] args) {
        ServerSocket servSock = null;
        String[] numsFromFile = null;
        try {
            numsFromFile = readFileToArray("test_nums.txt");
            String[] chunkedData = chunkData(numsFromFile, 2);
            debugPrintStringArray(chunkedData);

            servSock = new ServerSocket(12456);

            while (true) {
                Socket conSock = servSock.accept();
                System.out.println(String.format("Accepted Connection From [%s:%s]",
                        conSock.getInetAddress().getHostAddress(), conSock.getPort()));

                ClientHandler ch = new ClientHandler(conSock, numsToMerge, "");
                Thread chThread = new Thread(ch);

                clientThreads.add(chThread);
                chThread.start();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static String[] chunkData(String[] data, int numOfChunks) {
        StringBuilder[] chunkedData = new StringBuilder[numOfChunks];
        int itemsPerChunk = data.length / numOfChunks;
        int remainingItems = data.length % numOfChunks;
        int k = 0;

        for (int i = 0; i < numOfChunks; i++) {
            chunkedData[i] = sliceData(data, k, k + itemsPerChunk);
            k = k + itemsPerChunk;
        }

        // Divide any remaining items among the chunkedData
        for (int i = 0; i < remainingItems; i++) {
            chunkedData[i].append(" ");
            chunkedData[i].append(data[k]);
            k++;
        }

        // Convert StringBuilder array to String array
        String[] builtStrings = new String[chunkedData.length];

        for (int i = 0; i < builtStrings.length; i++) {
            builtStrings[i] = chunkedData[i].toString();
        }

        return builtStrings;
    }

    public static StringBuilder sliceData(String[] data, int startIDX, int endIDX) {
        StringBuilder slice = new StringBuilder();
        for (int i = startIDX; i < endIDX; i++) {
            slice.append(" ");
            slice.append(data[i]);
        }

        return slice;
    }

    public static String[] readFileToArray(String fileName) throws FileNotFoundException {
        Scanner fileScn = new Scanner(new File(fileName));
        String line = fileScn.nextLine();
        fileScn.close();
        return line.split(":");
    }

    public static void debugPrintStringArray(String[] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Chunk " + (i + 1) + ":" + data[i]);
        }
    }
}
