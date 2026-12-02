import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable {
    private Socket conSock;
    private List<String> numsToMerge;
    private String dataChunk;
    private String delim;

    public ClientHandler(Socket conSock, List<String> numsToMerge, String dataChunk, String delim) {
        this.conSock = conSock;
        this.numsToMerge = numsToMerge;
        this.dataChunk = dataChunk;
        this.delim = delim;
    }

    public void run() {
        PrintWriter out = null;
        BufferedReader in = null;

        try {
            out = new PrintWriter(this.conSock.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(this.conSock.getInputStream()));

            out.println(delim);
            out.println(this.dataChunk);

            String sortChunk = in.readLine();
            this.numsToMerge.add(sortChunk);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
