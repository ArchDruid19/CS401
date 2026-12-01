import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        Socket clientSock = null;
        PrintWriter out = null;
        BufferedReader in = null;

        try {
            clientSock = new Socket("localhost", 12456);
            out = new PrintWriter(clientSock.getOutputStream());
            in = new BufferedReader(new InputStreamReader(clientSock.getInputStream()));

            clientSock.close();
        } catch (Exception e) {
            // TODO: handle exception
        } finally {

        }
    }

}
