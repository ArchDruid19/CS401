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
        int numberOfClients = 3;
        DataChunker dc = new DataChunker(":");

        try {
            numsFromFile = readFileToArray("test_nums.txt");
            String[] chunkedData = dc.chunkData(numsFromFile, numberOfClients);
            debugPrintStringArray(chunkedData);

            servSock = new ServerSocket(12456);

            for (int i = 0; i < numberOfClients; i++) {
                Socket conSock = servSock.accept();
                System.out.println(String.format("Accepted Connection From [%s:%s]",
                        conSock.getInetAddress().getHostAddress(), conSock.getPort()));

                ClientHandler ch = new ClientHandler(conSock, numsToMerge, chunkedData[i], ":");
                Thread chThread = new Thread(ch);

                clientThreads.add(chThread);
                chThread.start();
            }

            for (Thread t : clientThreads) {
                t.join();
            }

            List<Integer> tmp = convertStringToIntAry(numsToMerge.get(0));
            for (int i = 1; i < numsToMerge.size(); i++) {
                tmp = merge(tmp, convertStringToIntAry(numsToMerge.get(i)));
            }

            printAry(tmp);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {

        }
    }

    public static String[] readFileToArray(String fileName) throws FileNotFoundException {
        Scanner fileScn = new Scanner(new File(fileName));
        String line = fileScn.nextLine();
        fileScn.close();
        return line.split(":");
    }

    public static void debugPrintStringArray(String[] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Chunk " + (i + 1) + ": " + data[i]);
        }
    }

    public static List<Integer> convertStringToIntAry(String sortedChunk) {
        String[] splitChunk = sortedChunk.split(":");

        List<Integer> intChunk = new ArrayList<>();
        for (int i = 0; i < splitChunk.length; i++) {
            intChunk.add(Integer.parseInt(splitChunk[i]));
        }

        return intChunk;
    }

    public static List<Integer> merge(List<Integer> a1, List<Integer> a2) {
        List<Integer> out = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < a1.size() && j < a2.size()) {
            if (a1.get(i) <= a2.get(j)) {
                out.add(a1.get(i));
                i++;
            } else {
                out.add(a2.get(j));
                j++;
            }
        }

        while (i < a1.size()) {
            out.add(a1.get(i));
            i++;
        }

        while (j < a2.size()) {
            out.add(a2.get(j));
            j++;
        }

        return out;
    }

    public static void printAry(List<Integer> ary) {
        for (Integer i : ary) {
            System.out.println(i);
        }
    }
}
