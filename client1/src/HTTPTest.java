import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HTTPTest {
    public static void main(String[] args) throws Exception {

        String response = getWebpage("frankenmuthwelding.com", "/");
        ArrayList<String> links = findWebpageLinks(response);

        String response2 = getWebpage("frankenmuthwelding.com", "/" + links.get(0));

        System.out.println(response2);

        /*
         * File writeFile = new File("web.txt");
         * PrintWriter writer = new PrintWriter(writeFile);
         * 
         * writer.write(response);
         * 
         * writer.close();
         */
    }

    public static String getWebpage(String url, String path) throws IOException {
        Socket httpSocket = new Socket(url, 80);
        httpSocket.getOutputStream()
                .write(String.format("GET %s HTTP/1.1\r\nHost: %s\r\nConnection: close\r\n\r\n", path, url).getBytes());
        String response = new String(httpSocket.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        httpSocket.close();

        return response;

    }

    public static ArrayList<String> findWebpageLinks(String html) {
        String regx = "a href=\"([^\"]*)\"";

        Pattern patr = Pattern.compile(regx);
        Matcher mtchr = patr.matcher(html);

        ArrayList<String> links = new ArrayList<>();
        while (mtchr.find()) {
            String tmp = mtchr.group().split("=")[1].replaceAll("\"", "");
            links.add(tmp);
            System.out.println(tmp);
        }

        return links;
    }
}
