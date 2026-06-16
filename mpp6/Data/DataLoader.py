class DataLoader:
    @staticmethod
    def load_all_datasets(filename):
        datasets = []
        with open(filename, 'r') as f:
            for line in f.readlines():
                if line.strip():
                    data = line.strip().split(';')
                    capacity = int(data[1])
                    sizes = list(map(int, data[2].split(',')))
                    vals = list(map(int, data[3].split(',')))
                    items = [[i + 1, sizes[i], vals[i]] for i in range(len(sizes))]

                    datasets.append((capacity, items))
        return datasets