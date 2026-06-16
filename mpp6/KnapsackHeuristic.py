import time

class KnapsackHeuristic:

    def solve_heuristic(self, items, capacity):
        start = time.perf_counter()

        items_sorted = sorted(items, key=lambda x: x[2]/x[1], reverse=True)
        subset, curr_w, curr_v = [], 0, 0

        for item in items_sorted:
            if curr_w + item[1] <= capacity:
                subset.append(item)
                curr_w += item[1]
                curr_v += item[2]

        return subset, curr_v, curr_w, time.perf_counter() - start