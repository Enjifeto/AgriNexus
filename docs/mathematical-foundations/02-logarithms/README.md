# 02 – Logarithms

A logarithm is the **inverse of exponentiation**: it recovers the exponent when you know the base and the result. In algorithms, logarithms count how many times a problem can be repeatedly reduced, which is why they appear in binary search, balanced trees and divide-and-conquer analysis.

> **The question logarithms answer:** If I know the final quantity, how many multiplication or reduction steps produced it?

## Learning Goals

After working through this topic you should be able to:

- Define log_b(x) as the exponent y such that bʸ = x, and state the domain restrictions (b > 0, b ≠ 1, x > 0)
- Explain logarithms and exponentials as two directions of the same relationship
- Distinguish binary (log₂), natural (ln) and common (log₁₀) logarithms
- Derive why repeated halving of N elements takes log₂ N steps
- Explain why binary search and balanced binary trees have logarithmic cost
- Explain why the base does not matter in asymptotic analysis
- Implement repeated halving and binary search in C++ and verify the operation counts

## Contents

| File | Description |
|------|-------------|
| [definitions.md](definitions.md) | Logarithm, terminology, domain and range, special bases, floor and ceiling forms |
| [properties.md](properties.md) | Properties of logarithms |
| [logarithmic-identities.md](logarithmic-identities.md) | Product, quotient, power and change-of-base identities |
| [logarithms-in-algorithms.md](logarithms-in-algorithms.md) | Applications in algorithm analysis |

Suggested reading order: definitions, then properties, then identities, then logarithms in algorithms. Read [01-exponents](../01-exponents/README.md) first, since logarithms are defined in terms of exponents.

## Key Ideas

- log₂ 32 = 5 because 2⁵ = 32
- log_b(bˣ) = x and b^(log_b x) = x
- If N / 2ᵏ = 1, then k = log₂ N
- ⌊log₂ n⌋ is the number of halvings from n down to 1
- log_a N = log_b N / log_b a, so changing the base only changes a constant factor and O(log₂ N) = O(ln N)
- A balanced binary tree with N nodes has about log₂(N + 1) levels, but an unbalanced one can degrade to O(N)

## Connection to the Code

| Area | Location |
|------|----------|
| C++ implementations and experiments | `src/chapter01-foundations/logarithms/` |
| Suggested files | `repeated_halving.cpp`, `binary_search.cpp`, `logarithm_experiments.cpp` |
| Related analysis code | `src/chapter02-analysis/logarithmic-algorithms/` |
| Tests | `tests/mathematics/` |
| Experiment results | `experiments/operation-counting/` |

Measure the number of divisions in repeated halving and the number of comparisons in binary search for increasing input sizes, then compare them with the predicted ⌊log₂ N⌋ and ⌊log₂ N⌋ + 1.

## Related Topics

- [01-exponents](../01-exponents/README.md): the inverse operation
- [03-mathematical-series](../03-mathematical-series/README.md): sums that lead to logarithmic bounds, such as the harmonic series
- [05-recursion](../05-recursion/README.md): recurrences like T(N) = T(N/2) + 1 solve to O(log N)
- [06-complexity-theory](../06-complexity-theory/README.md): growth classes and the placement of logarithmic time
