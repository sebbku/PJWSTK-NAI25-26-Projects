from Huffman import Huffman


def main():
    processor = Huffman()
    codes, encoded, length = processor.encode(input("Enter text to encode: "))

    print(codes)
    print(encoded)
    print(length)

if __name__ == '__main__':
    main()