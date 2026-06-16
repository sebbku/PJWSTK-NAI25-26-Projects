import random
from Data.DataLoader import DataLoader
from KnapsackBruteForce import KnapsackBruteForce
from KnapsackHeuristic import KnapsackHeuristic


def main():
    loader = DataLoader()
    all_data = loader.load_all_datasets('Data/plecak.txt')

    idx = random.randint(0, len(all_data) - 1)
    cap, items = all_data[idx]

    h = KnapsackHeuristic()
    bf = KnapsackBruteForce()

    h_items, h_val, h_cap, h_time = h.solve_heuristic(items, cap)
    print(f"Zestaw numer: {idx + 1}")

    print(f"Algorytm heurystyczny: wartość {h_val}, czas {h_time:.6f}s")

    bf_items, bf_val, bf_cap, bf_count, bf_time = bf.solve_brute(items, cap)
    print(f"Algorytm brute force: wartość {bf_val}, czas {bf_time:.6f}s, sprawdzono {bf_count} zestawów")


if __name__ == '__main__':
    main()