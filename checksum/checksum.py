MAX_16_BIT_VALUE: int = 65535


def print_groups(groups: list):
    for grp in groups:
        print(grp)
        # Shift right 8 bits to get the first ascii byte
        first_let = grp >> 8
        # Set first 8 bits so they are all 0, and
        # preserve the last 8 bits by masking with 0xFF
        second_let = grp & 0b0000000011111111
        print(chr(first_let), chr(second_let))


def get_int16(first_ascii: int, second_ascii) -> int:
    # Put the first ascii byte at the beginning by shifting
    # left 8 bits, then OR the second ascii byte so its added to
    # the end
    comp_int = (first_ascii << 8) | second_ascii
    print(comp_int)
    return comp_int


def group_by_16bit(data: str):
    groups: int = []
    data_len = len(data)

    reps = int(data_len / 2)

    i = 0
    j = 0

    while i < reps:
        groups.append(get_int16(ord(data[j]), ord(data[j + 1])))
        i += 1
        j += 2

    if data_len % 2 != 0:
        groups.append(get_int16(ord(data[j]), 0))

    return groups


def perform_1_comp_addition(groups: list) -> int:
    total = 0
    for item in groups:
        total += item

        # wrap around addition to avoid 16 bit overflow
        if total > 0xFFFF:
            total = (total - (0xFFFF + 1)) + 1

    print(total)
    return total


def get_checksum(data: str):
    groups_16bit = group_by_16bit(data)
    original = perform_1_comp_addition(groups_16bit)
    checksum = ~original & 0xFFFF

    print(True if original + checksum == 0xFFFF else False)

    return checksum


def main():
    # groups = group_by_16bit("Hello")
    # print_groups(groups)
    # print(perform_1_comp_addition(groups))
    get_checksum("HELLO")
    pass


if __name__ == "__main__":
    main()
