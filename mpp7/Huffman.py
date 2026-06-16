import heapq
from collections import Counter

class Huffman:

    class Node:
        def __init__(self, char, freq):
            self.char = char
            self.freq = freq
            self.left = None
            self.right = None

        def __lt__(self, other):
            return self.freq < other.freq

    def encode(self, text):
        if not text: return {}, "", 0

        freqs = Counter(text)
        heap = [self.Node(char, freq) for char, freq in freqs.items()]
        heapq.heapify(heap)

        while len(heap) > 1:
            node1, node2 = heapq.heappop(heap), heapq.heappop(heap)
            merged = self.Node(None, node1.freq + node2.freq)
            merged.left, merged.right = node1, node2
            heapq.heappush(heap, merged)

        root = heap[0]
        codes = {}

        def build_codes(node, prefix):
            if node.char is not None:
                codes[node.char] = prefix
            else:
                build_codes(node.left, prefix + "0")
                build_codes(node.right, prefix + "1")

        build_codes(root, "")
        encoded_text = "".join(codes[char] for char in text)
        return codes, encoded_text, len(encoded_text)