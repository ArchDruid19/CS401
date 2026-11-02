ranges = {"A": 126, "B": 191, "C": 223}


def main():
    testIP = "177.10.01.84"
    testMask = "255.255.0.0"
    splitIP: list = split_values_on_dot(testIP)

    networkStart = splitIP[0]

    if networkStart <= ranges["A"] and networkStart >= 1:
        network = splitIP[0]
        host = splitIP[1:]
        print("A")
    elif networkStart > ranges["A"] and networkStart <= ranges["B"]:
        network = splitIP[0:2]
        host = splitIP[2:]
        print("B")
    elif networkStart > ranges["B"] and networkStart <= ranges["C"]:
        network = splitIP[0:3]
        host = splitIP[3:]
        print("C")

    print(network)
    print(host)

    pass


def count_consec_1(mask: str):
    pass


def split_values_on_dot(value: str):
    splitVal: list = value.split(".")
    for i in range(0, len(splitVal)):
        splitVal[i] = int(splitVal[i])
    return splitVal


if __name__ == "__main__":
    main()
