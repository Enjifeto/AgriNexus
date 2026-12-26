# Exponents: Definitions

## 1. The Problem Exponents Solve

Exponents answer this question:

> If I start with a quantity and repeatedly multiply by the same factor, how much will I have?

Take one bacterium that divides into two after every time interval:

| Interval | Calculation | Population |
|----------|-------------|------------|
| 0 | starting population | 1 |
| 1 | 1 × 2 | 2 |
| 2 | 1 × 2 × 2 | 4 |
| 3 | 1 × 2 × 2 × 2 | 8 |
| 4 | 1 × 2 × 2 × 2 × 2 | 16 |
| 5 | 1 × 2 × 2 × 2 × 2 × 2 | 32 |

Writing out every factor is tedious, so we use a compact notation:

```
2 × 2 × 2 × 2 × 2 = 2⁵ = 32
```

**An exponent is a compact notation for repeated multiplication.**

## 2. Exponentiation

Exponentiation is written **bⁿ** and read "b raised to the power n".

| Part | Name | Meaning (positive integer n) | In 2⁵ = 32 |
|------|------|------------------------------|------------|
| b | **base** | the factor being multiplied | 2 |
| n | **exponent** (power) | how many copies of the base are multiplied | 5 |
| bⁿ | **result** (a power of b) | the value after the multiplication | 32 |

Exponentiation can be seen as a function that takes a base and an exponent and returns a result:

```
f(b, n) = bⁿ        f(2, 3) = 8        f(3, 3) = 27
```

The **operation** (computing a power) is not the same thing as the **growth pattern** (what happens to bⁿ as n increases). Section 4 covers the pattern.

## 3. Definition by Type of Exponent

### 3.1 Positive integer exponent

```
bⁿ = b · b · … · b        (n factors)
```

Examples: 3⁴ = 3 · 3 · 3 · 3 = 81 and 2⁵ = 32.

Recursive form (how it is usually implemented):

```
b¹ = b
bⁿ = b · bⁿ⁻¹        for n > 1
```

### 3.2 Zero exponent

For nonzero b:

```
b⁰ = 1
```

This is the only choice that keeps bᵐ / bⁿ = bᵐ⁻ⁿ consistent when m = n. The expression 0⁰ is undefined in general mathematics, though combinatorics and many programming contexts treat it as 1.

### 3.3 Negative integer exponent

For nonzero b and positive integer n:

```
b⁻ⁿ = 1 / bⁿ
```

Examples: 2⁻³ = 1/8 and 10⁻² = 0.01.

### 3.4 Rational exponent

For b > 0 and integers m, n with n > 0:

```
b^(m/n) = ⁿ√(bᵐ) = (ⁿ√b)ᵐ
```

In particular b^(1/2) = √b.

### 3.5 Real exponent

For b > 0 and real x, bˣ is defined as the limit of bʳ over rational numbers r approaching x. Equivalently, bˣ = e^(x · ln b).

Positive integer exponents are the starting point in this project because they connect most directly to algorithms. The other cases extend the same idea beyond counting whole copies of a factor.

## 4. Exponential Functions and Exponential Growth

A function of the form

```
f(x) = bˣ,      b > 0, b ≠ 1
```

is an **exponential function**. When the variable appears in the exponent, the quantity follows an **exponential model**. For the bacterial example:

```
P(t) = P₀ × 2ᵗ
```

where P₀ is the starting population, t is the number of intervals, 2 is the growth factor and P(t) is the population after t intervals.

- If **b > 1**, f grows as x increases (**exponential growth**).
- If **0 < b < 1**, f shrinks as x increases (**exponential decay**).
- f(x) > 0 for all real x, and f(0) = 1.

Each increase of the exponent by 1 multiplies the result by b. The factor stays constant, but the absolute increase keeps getting larger:

| Exponent step | Result change | Absolute increase |
|---------------|---------------|-------------------|
| 5 → 6 | 32 → 64 | 32 |
| 10 → 11 | 1,024 → 2,048 | 1,024 |

### The natural exponential

The base **e ≈ 2.71828** gives the natural exponential function **eˣ** (also written exp(x)), which equals its own derivative.

## 5. Multiplication Versus Addition of Powers

These expressions look similar but are different operations:

```
2³ × 2³ = 8 × 8 = 64 = 2⁶
2³ + 2³ = 8 + 8 = 16 = 2⁴
```

Multiplying powers with the same base adds the exponents. Adding two equal powers only doubles the value, which adds 1 to the exponent. The laws that follow from this are derived in [properties.md](properties.md).

## 6. Common Terms

| Term | Meaning |
|------|---------|
| Square | b² |
| Cube | b³ |
| Power of two | 2ⁿ for a non-negative integer n (1, 2, 4, 8, 16, …) |
| Power of ten | 10ⁿ |
| Perfect power | An integer that equals bᵏ for integers b > 1, k > 1 |
| Scientific notation | A number written as m × 10ⁿ with 1 ≤ m < 10 |

## 7. Exponents in Algorithms

- **2ⁿ counts possibilities.** There are 2ⁿ binary strings of length n, because each of the n independent positions has two values (0 or 1). For example 2 × 2 × 2 = 2³ = 8 strings of length 3.
- **Subsets.** A set of n items has 2ⁿ subsets, since every item is either included or not. With n = 20 that is 2²⁰ = 1,048,576 subsets, so a small input can produce a huge search space.
- **Exponential time.** An algorithm that runs in O(cⁿ) for a constant c > 1 becomes impractical quickly as n grows.
- **Tree levels.** A completely filled binary tree has 2ʰ nodes at level h.
- **Fast exponentiation.** Computing bⁿ by repeated multiplication takes O(n) multiplications. Exponentiation by squaring takes O(log n), using the laws of exponents.

### C++ reference sketch

```cpp
// Simple integer power: n multiplications, O(n)
// Note: the result overflows long long for large values.
long long power(long long base, unsigned int exponent) {
    long long result = 1;
    for (unsigned int i = 0; i < exponent; ++i)
        result *= base;
    return result;
}
```

## 8. See Also

- [properties.md](properties.md): laws of exponents, derived from multiplication
- [mathematical-examples.md](mathematical-examples.md): worked examples
- [computational-applications.md](computational-applications.md): use in algorithms
- [../02-logarithms/definitions.md](../02-logarithms/definitions.md): the inverse operation
