# Space complexity

Auxiliary space measures extra memory the algorithm needs beyond the input and, by the convention used here, the returned output. Mention output space separately when its size can grow. A few indexes take constant extra space. A map with one entry per distinct value can take linear extra space.

Count the call stack too. If a recursive call waits for another recursive call to finish, its local state is still live. A depth of `h` can therefore use `O(h)` stack space even without allocating an explicit array.

In [Add Two Numbers](../07-linked-list/0002-add-two-numbers/README.md), the carry and references occupy constant working space. The new list itself grows with the number of result digits.
