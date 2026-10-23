import http.client
import re
import urllib.parse
from pathlib import PurePosixPath

visitedNodes: set = set()
nodesToVisit: list = []


def main():
    # DFS of links within a root webpage
    rootHost = "frankenmuthwelding.com"
    linkPat = r"a href=\"([^\"]*)\""
    visitedNodes.add("index.html")
    nodesToVisit.append("index.html")

    with open("files.txt", "w") as file:
        while nodesToVisit:
            conn = http.client.HTTPSConnection(rootHost)
            pathToVisit: str = nodesToVisit.pop()
            conn.request("GET", f"/{pathToVisit}")

            resp = conn.getresponse()

            try:
                htmlBody = resp.read().decode("utf-8")
                htmlLinks: list = re.findall(linkPat, htmlBody)
                for link in htmlLinks:
                    safeLink = urllib.parse.quote(link, safe="/")
                    if safeLink not in visitedNodes:
                        visitedNodes.add(safeLink)
                        nodesToVisit.append(safeLink)
                file.write(pathToVisit + "\n")
            except UnicodeDecodeError:
                fileExtension = PurePosixPath(pathToVisit).suffix
                file.write(f"CANNOT DECODE [{fileExtension}]: {pathToVisit}\n")

            conn.close()
    print("All files found!")
    pass


if __name__ == "__main__":
    main()
