import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private Socket conSock;

    public ClientHandler(Socket conSock) {
        this.conSock = conSock;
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
