MAX_16_BIT = 65535


def print_checksum_vals(checksum_vals: list):
    print(f"ORG:{checksum_vals[0]:016b}({hex(checksum_vals[0])})")
    print(f"CHK:{checksum_vals[1]:016b}({hex(checksum_vals[1])})")


def get_checksum_vals(ascii_words: list):
    total = 0
    for i in range(0, len(ascii_words)):
        total += ascii_words[i]

        # If the total is above the 16-bit integer
        # limit, take the front bit, chop it off, and
        # add it to the back
        # In this case, as soon as the total goes over 65535,
        # we chop off the front bit (2^16 = 65536),
        if total > MAX_16_BIT:
            total = (total - 65536) + 1
    # 1's complement using NOT and a mask
    return [total, ~total & 0b1111111111111111]


def get_16bit_checksum(data: str):
    word_len = len(data)
    ascii_words = []

    for chr in data:
        ascii_words.append(ord(chr))

    # If the word has an odd length, we make it
    # even as each group of 2 MUST be 16 bits
    if word_len % 2 != 0:
        ascii_words.append(0)

    # For 6 words, we need 3 reps to group by 2
    # Or; for n words, we need n/m reps, where m is the
    # number of elements we want per group
    reps = len(ascii_words) / 2
    i = 0
    while i < reps:
        tmp = int(f"{ascii_words[0]:08b}{ascii_words[1]:08b}", 2)
        print(tmp)
        # Pop out 2 (m) elements from the front and add
        # them to a the temp group
        for t in range(0, 2):
            ascii_words.pop(0)
        ascii_words.append(tmp)
        i += 1

    sums = get_checksum_vals(ascii_words)
    print(sums)
    print(True if sum(sums) == MAX_16_BIT else False)
    print_checksum_vals(sums)


def main():
    get_16bit_checksum("Hello")
    pass


if __name__ == "__main__":
    main()
