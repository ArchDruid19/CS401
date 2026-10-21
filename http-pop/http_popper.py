import http.client
import re
import urllib.parse

visitedNodes: set = set()
nodesToVisit: list = []


def main():
    rootHost = "frankenmuthwelding.com"
    linkPat = r"a href=\"([^\"]*)\""
    visitedNodes.add("index.html")
    nodesToVisit.append("index.html")

    while nodesToVisit:
        conn = http.client.HTTPSConnection(rootHost)
        pathToVisit = nodesToVisit.pop()
        conn.request("GET", f"/{pathToVisit}")

        resp = conn.getresponse()

        try:
            htmlBody = resp.read().decode("utf-8")
            htmlLinks: list = re.findall(linkPat, htmlBody)
            for link in htmlLinks:
                safeLink = urllib.parse.quote(link, safe="/")
                if link not in visitedNodes:
                    visitedNodes.add(safeLink)
                    nodesToVisit.append(safeLink)
            print(pathToVisit)
        except UnicodeDecodeError:
            print(f"CANNOT DECODE: {pathToVisit}")

        conn.close()

    pass


if __name__ == "__main__":
    main()
