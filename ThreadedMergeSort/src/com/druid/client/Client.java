import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Arrays;

// Each client will sort its chunk of data, and then send it back
// to the server 
public class Client {
    private static String delim = "";

    public static void main(String[] args) {
        Socket clientSock = null;
        PrintWriter out = null;
        BufferedReader in = null;

        try {
            clientSock = new Socket("localhost", 12456);
            out = new PrintWriter(clientSock.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSock.getInputStream()));

            // Read in delimiter to use and the chunk recieved
            delim = in.readLine();
            String recChunk = in.readLine();

            System.out.println(recChunk);
            String sortedChunk = sortChunkedData(recChunk);
            System.out.println(sortedChunk);

            out.println(sortedChunk);

            clientSock.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {

        }
    }

    private static String sortChunkedData(String recChunk) {
        String[] splitChunk = recChunk.split(delim);
        int[] rtn = new int[splitChunk.length];

        for (int i = 0; i < splitChunk.length; i++) {
            rtn[i] = Integer.parseInt(splitChunk[i]);
        }

        Arrays.sort(rtn);

        for (int i = 0; i < splitChunk.length; i++) {
            splitChunk[i] = Integer.toString(rtn[i]);
        }

        return String.join(delim, splitChunk);
    }
}
