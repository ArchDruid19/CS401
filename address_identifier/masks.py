import argparse

# This is only for traditional routing and does not work
# for anything using CIDR

# argparse stuff
parser = argparse.ArgumentParser(description="test")
parser.add_argument("-ip", type=str, required=True, help="IP Address")
parser.add_argument("-mask", type=str, required=True, help="Subnet Mask")
args = parser.parse_args()


def main():
    splitMask: list = args.mask.split(".")
    splitBinMask: str = convert_dot_notation_to_binary(splitMask)
    maskPCount: int = get_mask_p_value(splitBinMask)

    splitIP: list = args.ip.split(".")
    splitIPBin: str = convert_dot_notation_to_binary(splitIP)
    ipNVal = get_n_value_of_ip(splitIP[0])

    sVals: list = get_s_value(maskPCount, ipNVal)
    hSVals: list = get_hs_value(maskPCount)

    print(f"IP = {args.ip}")
    print(f"Mask = {args.mask}")
    print(f"P = {maskPCount}")
    print(f"N = {ipNVal}")
    print(f"S = {sVals[0]}")
    print(f"Hs = {hSVals[0]}")
    print(f"Total subnets = {sVals[1]} (2^{sVals[0]})")
    print(f"Total hosts/subnet = {hSVals[1]} (2^{hSVals[0]})")


# Convert a string split on the . delimiter, to
# a single binary string
def convert_dot_notation_to_binary(splitItem: list) -> str:
    binSplitItem: list = list()
    for i in range(0, len(splitItem)):
        if splitItem[i].isdigit():
            splitItem[i] = int(splitItem[i])
            binSplitItem.append(f"{splitItem[i]:08b}")

    binStr: str = "".join(binSplitItem)
    return binStr


# Get P value of the binary version of the mask by counting from
# the MSB to the first 0 encountered
def get_mask_p_value(binaryMask: str) -> int:
    pCount = 0
    for k in binaryMask:
        if k == "1":
            pCount += 1
        else:
            break
    return pCount


def get_n_value_of_ip(firstOctet: int) -> int:
    nVal = 0
    if firstOctet >= 1 and firstOctet <= 126:
        nVal = 8
    elif firstOctet >= 128 and firstOctet <= 191:
        nVal = 16
    elif firstOctet >= 192 and firstOctet <= 223:
        nVal = 24
    elif firstOctet == 127:
        print("Reserved")
    else:
        print("Outside of normal classes")
    return nVal


# S = P - N; S is the number of subnet bits
# 2^(S) is defined as the number of subnets in the
# network
def get_s_value(pVal: int, nVal: int) -> list:
    sVal = pVal - nVal
    return [sVal, pow(2, sVal)]


# Hs = 32 - P; number of hosts per subnet
# (2^(Hs)) - 2 is defined as the total number of
# hosts per subnet (2 reserved for all 0's and all 255's)
def get_hs_value(pVal: int) -> list:
    hsVal = 32 - pVal
    return [hsVal, pow(2, hsVal) - 2]


if __name__ == "__main__":
    main()
