import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

public class Crawl {
    static Set<String> visitedPaths = new HashSet<>();
    static ArrayDeque<String> pathsToVisit = new ArrayDeque<>();

    public static void main(String[] args) throws Exception {

    }

    public static String getWebpageHTML(String url, String path) throws Exception {
        Socket httpSocket = new Socket(url, 80);
        httpSocket.getOutputStream()
                .write(String.format("GET %s HTTP/1.1\r\nHost: %s\r\nConnection: close\r\n\r\n", path, url).getBytes());
        String response = new String(httpSocket.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        httpSocket.close();

        visitedPaths.add(path);

        return response;
    }

}
