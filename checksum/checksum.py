import math as m


def compute_checksum(word: str):
    odd_col = []
    even_col = []
    i = 0

    while i < len(word):
        if i % 2 == 0:
            even_col.append(ord(word[i]))
        else:
            odd_col.append(ord(word[i]))
        i += 1

    odd_len = len(odd_col)
    even_len = len(even_col)

    if even_len < odd_len:
        even_col.append(0)
    elif odd_len < even_len:
        odd_col.append(0)

    even_byte = sum(even_col)
    odd_byte = sum(odd_col)
    normal_bytes = f"{even_byte:08b}{odd_byte:08b}"

    # 1's complement of the two values using a 16-bit mask
    reverse_bytes = f"{(~int(normal_bytes, 2)) & 0b1111111111111111:016b}"

    print(normal_bytes + ":" + hex(int(normal_bytes, 2)))
    print(reverse_bytes + ":" + hex(int(reverse_bytes, 2)))
    print(int(normal_bytes, 2) & int(reverse_bytes, 2))

    return


def main():
    print(compute_checksum("TEST"))
    # print(bin(ord("T")))
    pass


if __name__ == "__main__":
    main()
