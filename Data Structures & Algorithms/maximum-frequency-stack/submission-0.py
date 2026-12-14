class FreqStack:

    def __init__(self):
        self.freq = defaultdict(int)
        self.stacks = [[]]

    def push(self, val: int) -> None:
        count = self.freq[val] + 1
        self.freq[val] += 1
        if count == len(self.stacks):
            self.stacks.append([])
        self.stacks[count].append(val)

    def pop(self) -> int:
        res = self.stacks[-1].pop()
        self.freq[res] -= 1
        if not self.stacks[-1]:
            self.stacks.pop()
        return res


# Your FreqStack object will be instantiated and called as such:
# obj = FreqStack()
# obj.push(val)
# param_2 = obj.pop()