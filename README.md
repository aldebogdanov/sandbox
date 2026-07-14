# Min/Max Benchmark: Reduce vs Apply

Compares performance of two Clojure approaches for finding min/max in collections.

## Run benchmark

```bash
clojure -M:bench -m sandbox.core
```

## Results (1000 elements)

| Operation | Reduce | Apply | Difference |
|-----------|--------|-------|------------|
| min | 4.1 µs | 5.0 µs | 22% slower |
| max | 5.3 µs | 5.9 µs | 11% slower |

## Results (10,000 elements)

| Operation | Reduce | Apply | Difference |
|-----------|--------|-------|------------|
| min | 42.3 µs | 66.9 µs | 58% slower |
| max | 62.2 µs | 66.6 µs | 7% slower |

## Takeaway

**Reduce wins.** Apply's varargs expansion overhead scales with collection size. Use `reduce` for production code.
