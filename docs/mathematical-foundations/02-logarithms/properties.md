# Logarithms: Properties

The properties below are ordered from the simplest facts to the most advanced ideas. Every property is **derived from the exponent laws**, because a logarithm is just an exponent in disguise: log_b(x) = y means bʸ = x.

Conventions: the base b satisfies b > 0 and b ≠ 1, and all arguments are positive (x, y > 0) unless stated otherwise.

| Level | Topic | Core idea |
|-------|-------|-----------|
| 1 | Special values | log of 1, of the base, and the inverse relationship |
| 2 | The three core laws | Products, quotients and powers become sums, differences and multiples |
| 3 | Consequences | Reciprocals, roots and many factors |
| 4 | Sign, monotonicity and shape | Where a logarithm is positive, increasing, one-to-one |
| 5 | Change of base | Any logarithm from any other |
| 6 | Swapping base and argument | The identity a^(log_b c) = c^(log_b a) |
| 7 | Integer forms | Floor, ceiling, bits and digits |
| 8 | Growth and asymptotics | Slow growth, log(n!) and comparison with powers |
| 9 | Advanced cases and pitfalls | Recurrences, floating point, common mistakes |

---

## Level 1: Special Values and the Inverse Relationship

| Property | Statement | Reason |
|----------|-----------|--------|
| Log of one | log_b(1) = 0 | b⁰ = 1 |
| Log of the base | log_b(b) = 1 | b¹ = b |
| Log of a power of the base | log_b(bˣ) = x | The exponent is exactly x |
| Power of a log | b^(log_b x) = x | Raising b to the exponent that produces x gives x |

The last two say that **logarithms and exponentials undo each other**.

Examples: log₂(1) = 0, log₂(2) = 1, log₂(1024) = 10 because 2¹⁰ = 1024.

---

## Level 2: The Three Core Laws

Let u = log_b(x) and v = log_b(y). By definition x = bᵘ and y = bᵛ. Each law follows from the matching exponent law.

### Product rule

```
log_b(x · y) = log_b(x) + log_b(y)
```

Derivation: x · y = bᵘ · bᵛ = bᵘ⁺ᵛ, so log_b(xy) = u + v.

### Quotient rule

```
log_b(x / y) = log_b(x) − log_b(y)
```

Derivation: x / y = bᵘ / bᵛ = bᵘ⁻ᵛ.

### Power rule

```
log_b(xᵏ) = k · log_b(x)
```

Derivation: xᵏ = (bᵘ)ᵏ = bᵘᵏ, so log_b(xᵏ) = k · u.

### The correspondence

| Exponent law | Logarithm law |
|--------------|---------------|
| bᵐ × bⁿ = bᵐ⁺ⁿ | log(xy) = log x + log y |
| bᵐ / bⁿ = bᵐ⁻ⁿ | log(x/y) = log x − log y |
| (bᵐ)ⁿ = bᵐⁿ | log(xᵏ) = k · log x |

In words: **logarithms turn multiplication into addition, division into subtraction, and powers into multiplication.** This is why they were used to build slide rules, and why they turn exponential growth into something linear.

Example: log₂(8 · 16) = log₂ 8 + log₂ 16 = 3 + 4 = 7, and indeed 8 · 16 = 128 = 2⁷.

---

## Level 3: Consequences of the Core Laws

| Property | Statement | Derivation |
|----------|-----------|------------|
| Reciprocal | log_b(1/x) = −log_b(x) | Quotient rule with numerator 1, since log_b(1) = 0 |
| Root | log_b(ⁿ√x) = (1/n) · log_b(x) | Power rule with k = 1/n |
| Many factors | log_b(x₁ · x₂ · … · xₙ) = log_b x₁ + … + log_b xₙ | Product rule repeated |
| Negative power | log_b(x⁻ᵏ) = −k · log_b(x) | Power rule with negative k |
| Doubling the input | log₂(2x) = 1 + log₂(x) | Product rule |

The last row is the heart of logarithmic growth: **multiplying the input by a constant adds a constant to the output.** For base 2, doubling the input adds exactly 1.

---

## Level 4: Sign, Monotonicity and Shape

### Domain

log_b(x) is defined only for x > 0. As x approaches 0 from the right, log_b(x) goes to −∞ for b > 1, so the line x = 0 is a **vertical asymptote**.

### Sign (base b > 1)

| Argument | Value of log_b(x) |
|----------|-------------------|
| x > 1 | positive |
| x = 1 | zero |
| 0 < x < 1 | negative |

### Monotonicity

| Base | Behavior | Inequality |
|------|----------|------------|
| b > 1 | strictly increasing | x < y ⟺ log_b x < log_b y |
| 0 < b < 1 | strictly decreasing | x < y ⟺ log_b x > log_b y |

### One-to-one

```
log_b(x) = log_b(y)  ⟹  x = y
```

This lets us solve equations by comparing arguments, the same way the one-to-one property of bˣ lets us compare exponents.

### Shape

For b > 1 the graph rises steeply near 0 and then flattens. Each doubling of x adds only log_b(2) to the output, so growth keeps slowing down (the function is **concave**). It is the mirror image of y = bˣ across the line y = x.

---

## Level 5: Change of Base

```
log_b(x) = log_c(x) / log_c(b)
```

Derivation: let y = log_b(x), so bʸ = x. Take log_c of both sides: y · log_c(b) = log_c(x). Divide by log_c(b).

Corollaries:

| Property | Statement |
|----------|-----------|
| Reciprocal bases | log_b(a) = 1 / log_a(b) |
| Chain rule | log_a(b) · log_b(c) = log_a(c) |
| Power of the base | log_(bᵏ)(x) = (1/k) · log_b(x) |
| Inverse base | log_(1/b)(x) = −log_b(x) |

Examples:

- log₄(x) = (1/2) · log₂(x), because 4 = 2²
- log₂(x) = ln(x) / ln(2) ≈ 1.4427 · ln(x)
- log₂(x) = log₁₀(x) / log₁₀(2) ≈ 3.3219 · log₁₀(x)

**Base independence.** Changing the base multiplies the logarithm by a constant (1 / log_c b). Therefore in asymptotic analysis

```
O(log₂ n) = O(log₁₀ n) = O(ln n)
```

This contrasts with exponentials, where O(2ⁿ) and O(3ⁿ) are different classes.

---

## Level 6: Swapping Base and Argument

```
a^(log_b c) = c^(log_b a)
```

Derivation: take log_b of both sides. The left side gives log_b(c) · log_b(a). The right side gives log_b(a) · log_b(c). They are equal, so the original expressions are equal.

Examples:

- 2^(log₂ n) = n (the Level 1 inverse property)
- 3^(log₂ n) = n^(log₂ 3) ≈ n^1.585

This identity is used when solving divide-and-conquer recurrences, where the term n^(log_b a) appears (see Level 9).

---

## Level 7: Integer Forms: Floor, Ceiling, Bits and Digits

For a positive integer n:

| Expression | Meaning |
|------------|---------|
| ⌊log₂ n⌋ | position of the highest set bit of n, counting from 0 |
| ⌊log₂ n⌋ + 1 | number of bits needed to write n in binary |
| ⌈log₂ n⌉ | minimum number of bits needed to distinguish n different values |
| ⌊log₁₀ n⌋ + 1 | number of decimal digits of n |
| ⌊log_b n⌋ + 1 | number of digits of n in base b |

Facts:

- For a power of two, ⌊log₂ n⌋ = ⌈log₂ n⌉ = log₂ n exactly.
- Halving with integer division (rounding down) takes **⌊log₂ n⌋** steps to reach 1. Halving with rounding up takes **⌈log₂ n⌉** steps.
- For n ≥ 2: ⌊log₂(⌊n/2⌋)⌋ = ⌊log₂ n⌋ − 1, so each integer halving removes exactly one from the logarithm.
- The bit length of n equals ⌈log₂(n + 1)⌉.

Examples:

| n | ⌊log₂ n⌋ | ⌈log₂ n⌉ | bits in n |
|---|----------|----------|-----------|
| 1 | 0 | 0 | 1 |
| 5 | 2 | 3 | 3 |
| 8 | 3 | 3 | 4 |
| 1000 | 9 | 10 | 10 |

---

## Level 8: Growth and Asymptotics

### Logarithms grow slower than every positive power

For any ε > 0:

```
lim (n → ∞)  log n / n^ε = 0
```

So log n = o(n), and also (log n)ᵏ = o(n^ε) for any constants k and ε > 0. The standard ordering is:

```
1  <  log n  <  √n  <  n  <  n log n  <  n²
```

### How slowly does log₂ n grow?

| n | log₂ n |
|---|--------|
| 1,000 | ≈ 9.97 |
| 1,000,000 | ≈ 19.93 |
| 1,000,000,000 | ≈ 29.90 |
| 2⁶⁴ | 64 |

A billion elements need only about 30 halvings.

### Constants inside and outside

- log(n^k) = k · log n = Θ(log n) for any constant k
- log(c · n) = log n + log c = log n + O(1)
- log(2ⁿ) = n, so logarithms of exponential quantities are linear

### The logarithm of a factorial

```
log(n!) = log 1 + log 2 + … + log n = Θ(n log n)
```

Upper bound: n! ≤ nⁿ, so log(n!) ≤ n log n.
Lower bound: at least n/2 of the factors are ≥ n/2, so n! ≥ (n/2)^(n/2), giving log(n!) ≥ (n/2) · log(n/2).

Consequence: a comparison sort must distinguish n! orderings, so its decision tree has n! leaves and height at least log₂(n!) = Ω(n log n).

### Harmonic series

1 + 1/2 + 1/3 + … + 1/n = Θ(log n), more precisely ≈ ln n + 0.5772.

---

## Level 9: Advanced Cases and Pitfalls

### Recurrences that produce logarithms

| Recurrence | Reasoning | Solution |
|------------|-----------|----------|
| T(n) = T(n/2) + O(1) | log₂ n levels, constant work each | O(log n) |
| T(n) = 2T(n/2) + O(n) | log₂ n levels, n work each | O(n log n) |

For T(n) = a · T(n/b) + f(n), the number of leaves is a^(log_b n) = n^(log_b a), using the Level 6 identity. Comparing f(n) with n^(log_b a) is the idea behind the Master Theorem.

### Even slower growth

- **log log n** is the logarithm applied twice, and appears for example in some interpolation-search and priority-queue analyses.
- **Iterated logarithm** log\*(n) is the number of times log₂ must be applied before the result is at most 1. For example log\*(65536) = 4. It appears in the analysis of union-find.

### Negative and complex arguments

Over the reals, log_b(x) is undefined for x ≤ 0. Over the complex numbers, the logarithm of a negative number exists but is multivalued. This project uses real logarithms only.

### Computing in C++

- `std::log2`, `std::log` and `std::log10` return floating-point values that can be slightly inexact, so `(int)std::log2(n)` can be off by one for large integers.
- For exact integer logarithms use integer operations. Counting halvings with a loop is exact, and in C++20 `std::bit_width(n) - 1` gives ⌊log₂ n⌋ for n ≥ 1.
- Check that the argument is positive before calling a logarithm function. `std::log(0)` returns −∞ and a negative argument returns NaN.

### Common mistakes

| Wrong | Correct |
|-------|---------|
| log(x + y) = log x + log y | log(x · y) = log x + log y |
| log(x) · log(y) = log(xy) | log(x) + log(y) = log(xy) |
| log(x) / log(y) = log(x / y) | log(x) / log(y) = log_y(x) by change of base |
| (log x)ᵏ = log(xᵏ) | log(xᵏ) = k · log x, while (log x)ᵏ is a different quantity |
| log_b(0) = 0 | log_b(0) is undefined |
| log_b(x) for b = 1 | undefined, since 1ʸ = 1 for every y |
| O(log₂ n) ≠ O(ln n) | they are the same growth class |

---

## Summary

| # | Property | Level |
|---|----------|-------|
| 1 | log_b 1 = 0, log_b b = 1 | 1 |
| 2 | log_b(bˣ) = x and b^(log_b x) = x | 1 |
| 3 | log(xy) = log x + log y | 2 |
| 4 | log(x/y) = log x − log y | 2 |
| 5 | log(xᵏ) = k · log x | 2 |
| 6 | log(1/x) = −log x, log(ⁿ√x) = (1/n) log x | 3 |
| 7 | Increasing for b > 1, one-to-one, domain x > 0 | 4 |
| 8 | log_b x = log_c x / log_c b | 5 |
| 9 | a^(log_b c) = c^(log_b a) | 6 |
| 10 | ⌊log₂ n⌋ + 1 = bits in n | 7 |
| 11 | log n = o(n^ε), log(n!) = Θ(n log n) | 8 |
| 12 | Halving recurrences give O(log n) and O(n log n) | 9 |

## Verify the Properties in C++

```cpp
#include <cassert>
#include <cmath>
#include <iostream>

// Relative comparison for floating-point values
bool close(double x, double y) {
    return std::fabs(x - y) <= 1e-9 * std::fabs(y == 0 ? 1.0 : y);
}

int main() {
    double x = 12.5, y = 3.2, k = 4.0, a = 3.0, b = 7.0, c = 20.0;

    assert(close(std::log2(x * y), std::log2(x) + std::log2(y)));          // product rule
    assert(close(std::log2(x / y), std::log2(x) - std::log2(y)));          // quotient rule
    assert(close(std::log2(std::pow(x, k)), k * std::log2(x)));            // power rule
    assert(close(std::log2(1.0 / x), -std::log2(x)));                      // reciprocal
    assert(close(std::log2(x), std::log(x) / std::log(2.0)));              // change of base
    assert(close(std::pow(a, std::log(c) / std::log(b)),
                 std::pow(c, std::log(a) / std::log(b))));                 // a^(log_b c) = c^(log_b a)
    assert(close(std::pow(2.0, std::log2(x)), x));                         // inverse property

    std::cout << "All logarithm properties verified.\n";
    return 0;
}
```

## See Also

- [definitions.md](definitions.md): definitions of logarithms
- [logarithmic-identities.md](logarithmic-identities.md): identity reference
- [logarithms-in-algorithms.md](logarithms-in-algorithms.md): applications in algorithm analysis
- [../01-exponents/properties.md](../01-exponents/properties.md): the matching properties of the inverse operation
