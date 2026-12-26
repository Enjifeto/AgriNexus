# Logarithms: Definitions

## 1. The Problem Logarithms Solve

Logarithms answer the reverse of the exponent question:

> If I know the final quantity, how many multiplication or reduction steps produced it?

Suppose you enter a room with 32 objects, and you are told they came from repeatedly doubling an initial quantity of one. How many doublings happened? Reverse the process by halving until one remains:

```
32 → 16 → 8 → 4 → 2 → 1        5 halvings
```

The two questions side by side:

| Question | Answer |
|----------|--------|
| If I double 5 times starting from 1, what quantity do I get? (exponent) | 32 |
| I have 32. How many doublings produced it? (logarithm) | 5 |

## 2. Logarithm

For a base b > 0 with b ≠ 1, and a number x > 0:

```
log_b(x) = y      if and only if      bʸ = x
```

**log_b(x) is the exponent to which b must be raised to produce x.** The example above is written:

```
log₂(32) = 5        because 2⁵ = 32
```

Further examples:

- log₁₀(1000) = 3, because 10³ = 1000
- log₃(1/9) = −2, because 3⁻² = 1/9

## 3. Terminology

| Object | Meaning | In log₂(32) = 5 |
|--------|---------|-----------------|
| **b** | the **base**: the multiplication factor | 2 |
| **x** | the **argument** (input): the target quantity, positive | 32 |
| **y** | the **logarithm** (output): the required exponent | 5 |

Direction of the two operations:

- Exponentiation: base + exponent → result
- Logarithm: base + result → exponent

They are two directions of the same relationship, which is why they are inverse operations.

## 4. Domain and Range

For f(x) = log_b(x):

| Property | Value |
|----------|-------|
| Domain | x > 0 |
| Range | all real numbers |
| Base restriction | b > 0 and b ≠ 1 |
| log_b(1) | 0, for every valid base |
| log_b(b) | 1, for every valid base |

Why the restrictions exist:

- A base of 1 always produces 1, so it cannot distinguish different exponents.
- A base of 0 (or a negative base) does not provide the usual inverse relationship over the reals.
- A real logarithm requires a positive input, since no real power of a positive base is zero or negative.

Behavior: if **b > 1** the function is increasing but grows slowly. If **0 < b < 1** it is decreasing.

## 5. Inverse Relationship with Exponents

```
log_b(bˣ) = x          for all real x
b^(log_b(x)) = x       for all x > 0
```

Graphically, the graphs of y = bˣ and y = log_b(x) are mirror images across the line y = x: the coordinates of corresponding points are exchanged. For example (5, 32) on y = 2ˣ corresponds to (32, 5) on y = log₂(x).

## 6. Special Bases and Notation

| Name | Notation | Base | Typical use |
|------|----------|------|-------------|
| Binary logarithm | log₂(x), lg(x) | 2 | Computer science, algorithm analysis |
| Natural logarithm | ln(x) | e ≈ 2.71828 | Calculus, analysis |
| Common logarithm | log₁₀(x), log(x) | 10 | Engineering, scientific notation |

In mathematics texts "log" often means the natural log, in engineering often base 10, and in computer science usually base 2. State the base whenever it matters.

## 7. Floor and Ceiling of Logarithms

Algorithms use integer-valued forms:

- **⌊log₂ n⌋**: the number of times n can be halved (with integer division) before reaching 1, and the position of the highest set bit of n
- **⌊log₂ n⌋ + 1**: the number of bits needed to write n in binary
- **⌈log₂ n⌉**: the minimum number of bits needed to distinguish n different values

For powers of two, floor and exact value agree: ⌊log₂ 32⌋ = log₂ 32 = 5.

## 8. Why Logarithmic Growth Happens

Suppose a problem has N elements and every step halves what remains:

```
after 1 step:   N / 2
after 2 steps:  N / 2²
after k steps:  N / 2ᵏ
```

We stop when about one element remains:

```
N / 2ᵏ = 1   →   N = 2ᵏ   →   k = log₂ N
```

**Logarithmic growth appears when an algorithm repeatedly reduces the remaining problem by a fixed factor.** The logarithm appears because we are reversing repeated multiplication by 2.

## 9. Logarithms in Algorithms

- **Binary search.** Each comparison discards about half the remaining range: 32 → 16 → 8 → 4 → 2 → 1. A successful search takes at most about ⌊log₂ N⌋ + 1 comparisons.
- **Balanced binary trees.** A completely filled tree with levels 0 through h holds 2^(h+1) − 1 nodes, so the number of levels grows like log₂(N + 1). This guarantee only holds while the tree stays balanced; an unbalanced binary search tree can degrade to a chain with O(N) search time.
- **Divide and conquer.** Algorithms that halve the problem produce a log N factor in their running time.
- **Logarithmic time.** An algorithm is logarithmic if its running time is O(log N).
- **Base independence.** log_a(N) and log_b(N) differ by a constant factor, since log_a N = log_b N / log_b a. So O(log₂ N) = O(log₁₀ N) = O(ln N).

### C++ reference sketch

```cpp
// Number of times n can be halved before reaching 1: floor(log2(n)).
// Defined only for n >= 1; returns 0 otherwise.
int countHalvings(int n) {
    int steps = 0;
    while (n > 1) {
        n /= 2;
        ++steps;
    }
    return steps;
}
```

## 10. See Also

- [properties.md](properties.md): properties of logarithms
- [logarithmic-identities.md](logarithmic-identities.md): product, quotient, power and change-of-base identities
- [logarithms-in-algorithms.md](logarithms-in-algorithms.md): applications in algorithm analysis
- [../01-exponents/definitions.md](../01-exponents/definitions.md): the inverse operation
