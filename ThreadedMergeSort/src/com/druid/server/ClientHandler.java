import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable {
    private Socket conSock;
    private List<String> numsToMerge;
    private String dataChunk;

    public ClientHandler(Socket conSock, List<String> numsToMerge, String dataChunk) {
        this.conSock = conSock;
        this.numsToMerge = numsToMerge;
        this.dataChunk = dataChunk;
    }

    public void run() {
        PrintWriter out = null;
        BufferedReader in = null;

        try {
            out = new PrintWriter(this.conSock.getOutputStream());
            in = new BufferedReader(new InputStreamReader(this.conSock.getInputStream()));
        } catch (Exception e) {
            // TODO: handle exception
        }

    }
}
