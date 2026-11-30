import argparse

parser = argparse.ArgumentParser(
    description="Input IPv6, output the compressed version"
)
parser.add_argument("ipv6")
args = parser.parse_args()


def main():
    splitIPv6: list = args.ipv6.split(":")
    if len(splitIPv6) != 8:
        return

    compressedIPv6: str = ""
    for item in splitIPv6:
        stripItem: str = item.lstrip("0")
        if len(stripItem) == 0:
            compressedIPv6 += "0:"
            continue
        compressedIPv6 += stripItem + ":"
    print(compressedIPv6.strip(":"))

if __name__ == "__main__":
    main()
