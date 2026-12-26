# 01 – Exponents

Exponents are a compact way to describe **repeated multiplication**. In data structures and algorithms they explain why some problems explode in size (subsets, binary strings, brute-force search) and they provide the tools for fast algorithms such as exponentiation by squaring.

> **The question exponents answer:** If I repeatedly multiply by the same factor, how much will I have?

## Learning Goals

After working through this topic you should be able to:

- Explain what the base, exponent and result are, and what 2⁵ = 32 means in terms of repeated multiplication
- Extend the idea to zero, negative, rational and real exponents
- Derive the laws of exponents from the meaning of multiplication, instead of memorizing them
- Recognize exponential growth and explain why it becomes impractical so quickly
- Connect 2ⁿ to binary strings, subsets, tree levels and exponential-time algorithms
- Implement simple and fast power functions in C++ and compare their operation counts

## Contents

| File | Description |
|------|-------------|
| [definitions.md](definitions.md) | Exponentiation, terminology, exponent types, exponential functions and growth |
| [properties.md](properties.md) | Laws of exponents, derived from multiplication |
| [mathematical-examples.md](mathematical-examples.md) | Worked examples and practice problems |
| [computational-applications.md](computational-applications.md) | Exponents in algorithms and C++ implementations |

Suggested reading order: definitions, then properties, then examples, then computational applications.

## Key Ideas

- bⁿ means b multiplied by itself n times (for positive integer n)
- bᵐ × bⁿ = bᵐ⁺ⁿ, bᵐ / bⁿ = bᵐ⁻ⁿ and (bᵐ)ⁿ = bᵐⁿ
- Multiplying equal powers is not the same as adding them: 2³ × 2³ = 2⁶, but 2³ + 2³ = 2⁴
- 2ⁿ counts the possibilities of n independent binary choices
- Exponentiation by squaring computes bⁿ in O(log n) multiplications instead of O(n)

## Connection to the Code

| Area | Location |
|------|----------|
| C++ implementations and experiments | `src/chapter01-foundations/exponents/` |
| Suggested files | `simple_power.cpp`, `fast_power.cpp`, `exponent_experiments.cpp` |
| Tests | `tests/mathematics/` |
| Experiment results | `experiments/operation-counting/` |

Each experiment should record both the theoretical operation count and the actual count. Avoid timing comparisons when the result overflows or when the run is too short to measure meaningfully.

## Related Topics

- [02-logarithms](../02-logarithms/README.md): the inverse operation. If exponents ask "how much?", logarithms ask "how many steps?"
- [03-mathematical-series](../03-mathematical-series/README.md): sums of powers, such as 1 + 2 + 4 + … + 2ʰ = 2ʰ⁺¹ − 1
- [05-recursion](../05-recursion/README.md): the recursive definition bⁿ = b · bⁿ⁻¹
- [06-complexity-theory](../06-complexity-theory/README.md): exponential-time problems
