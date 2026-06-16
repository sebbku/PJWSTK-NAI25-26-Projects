import time
class KnapsackBruteForce:

    def solve_brute(self, items, capacity):
        start = time.perf_counter()
        best_val, best_set, count = 0, [], 0

        n = len(items)

        for i in range(1 << n):
            count += 1

            if count % 10_000_000 == 0:
                print(f"Sprawdzono {count} kombinacji")

            curr_w, curr_v, subset = 0, 0, []
            for j in range(n):
                if (i >> j) & 1:
                    curr_w += items[j][1]
                    curr_v += items[j][2]
                    subset.append(items[j])
            if curr_w <= capacity and curr_v > best_val:
                best_val, best_set = curr_v, subset
        return best_set, best_val, sum(x[1] for x in best_set), count, time.perf_counter() - start