def main():
    testStr = "100"
    stack = []

    for chr in testStr:
        stack.append(chr)

    reconStr = ""
    for itm in range(0, len(testStr)):
        tmp = stack.pop()
        print(tmp)
        reconStr = reconStr + tmp
    print(reconStr)
    pass

if __name__ == "__main__":
    main()
