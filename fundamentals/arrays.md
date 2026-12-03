# Arrays

An array holds values in numbered positions. If `nums = [8, 3, 5]`, the expression `nums[0]` reads 8, and the last position is `nums.length - 1`. A loop with `i < nums.length` stops before the index goes out of bounds.

Reading an element at a known index is constant time. Finding a value without other information may require checking every element. If you sort an array first, remember that the new positions can differ from the original indexes.

Try tracing the index by hand on `[8, 3, 5]`. Record its value before and after each iteration. Then compare a single scan with a loop that enumerates every pair.
