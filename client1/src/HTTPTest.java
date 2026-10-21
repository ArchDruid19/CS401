import java.io.IOException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HTTPTest {
        static ArrayDeque<String> allLinks = new ArrayDeque<>();
        static Set<String> visitedLinks = new HashSet<>();
    public static void main(String[] args) throws Exception {
        String rootResponse = getWebpageInfo("frankenmuthwelding.com", "/index.html");
        findWebpageLinks(rootResponse);
        printStack(allLinks);
        printList(visitedLinks);
        while (!allLinks.isEmpty()) {
            System.out.println();
            String newPath = allLinks.pop();
            if (!visitedLinks.contains(newPath)) {
                String response2 = getWebpageInfo("frankenmuthwelding.com", newPath);
                findWebpageLinks(response2);
                printStack(allLinks);
                printList(visitedLinks);
            }
        }
    }

    public static String getWebpageInfo(String url, String path) throws IOException {
        System.out.println("GETTING LINKS FROM: " + url + path);
        Socket httpSocket = new Socket(url, 80);
        httpSocket.getOutputStream()
                .write(String.format("GET %s HTTP/1.1\r\nHost: %s\r\nConnection: close\r\n\r\n", path, url).getBytes());
        String response = new String(httpSocket.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        httpSocket.close();

        visitedLinks.add(path);

        return response;

    }

    public static void findWebpageLinks(String html) {
        String regx = "a href=\"([^\"]*)\"";
        Pattern patr = Pattern.compile(regx);
        Matcher mtchr = patr.matcher(html);

        while (mtchr.find()) {
            String tmp = "/" + mtchr.group().split("=")[1].replaceAll("\"", "");
            if (!visitedLinks.contains(tmp)) {
                allLinks.push(tmp);
            } else {
                System.out.println("SKIPPED: " + tmp);
            }
        }
    }

    public static void printStack(ArrayDeque<String> stack) {
        for (String i : stack) {
            System.out.println(i);
        }
    }

    public static void printList(Set<String> list) {
        for (String i : list) {
            System.out.println("VISITED: " + i);
        }
    }
}
