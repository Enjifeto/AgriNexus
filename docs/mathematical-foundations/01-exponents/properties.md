# Exponents: Properties

The properties below are ordered from the simplest facts to the most advanced ideas. Each level builds on the previous one, and every law is **derived** from the meaning of multiplication instead of being memorized.

Conventions: unless stated otherwise, the base b is positive, and m, n are exponents. Integer exponents are used until Level 5 introduces rational and real ones.

| Level | Topic | Core idea |
|-------|-------|-----------|
| 1 | Special values | What happens at 0, 1 and −1 |
| 2 | The three core laws | Add, subtract and multiply exponents |
| 3 | Products and quotients inside a power | Distribute the exponent |
| 4 | Negative exponents | Reciprocals keep the laws consistent |
| 5 | Rational exponents | Roots as fractional powers |
| 6 | Real exponents and function behavior | Monotonicity, positivity, one-to-one |
| 7 | Natural exponential and change of base | Every exponential is eˣ in disguise |
| 8 | Growth and sums | Geometric sums, dominance of exponentials |
| 9 | Advanced cases and pitfalls | Towers, overflow, common mistakes |

---

## Level 1: Special Values

| Property | Statement | Reason |
|----------|-----------|--------|
| Exponent one | b¹ = b | One copy of b |
| Exponent zero | b⁰ = 1 (b ≠ 0) | See derivation below |
| One as base | 1ⁿ = 1 | Multiplying 1 by itself changes nothing |
| Zero as base | 0ⁿ = 0 for n > 0 | Any factor of 0 makes the product 0 |
| Minus one as base | (−1)ⁿ = 1 if n is even, −1 if n is odd | Signs cancel in pairs |
| Positive base | b > 0 ⟹ bⁿ > 0 | A product of positive numbers is positive |

**Why b⁰ = 1.** Dividing a power by itself gives 1. Using the quotient law (Level 2):

```
bⁿ / bⁿ = 1      and      bⁿ / bⁿ = bⁿ⁻ⁿ = b⁰      so      b⁰ = 1
```

The expression 0⁰ is undefined in general mathematics. Combinatorics and many programming contexts treat it as 1.

---

## Level 2: The Three Core Laws

### Law A: Product of powers with the same base

```
bᵐ × bⁿ = bᵐ⁺ⁿ
```

Derivation: 2³ × 2² = (2 · 2 · 2) × (2 · 2) = 2 · 2 · 2 · 2 · 2 = 2⁵. Two groups of repeated factors are combined, so the **counts add**.

### Law B: Quotient of powers with the same base

```
bᵐ / bⁿ = bᵐ⁻ⁿ        (b ≠ 0)
```

Derivation: 2⁵ / 2² = (2 · 2 · 2 · 2 · 2) / (2 · 2) = 2 · 2 · 2 = 2³. Division removes matching factors, so the **counts subtract**.

### Law C: Power of a power

```
(bᵐ)ⁿ = bᵐⁿ
```

Derivation: (2³)² = (2 · 2 · 2)(2 · 2 · 2) = 2⁶. A whole group of m factors is repeated n times, so the **counts multiply**.

| Operation on powers | Effect on exponents |
|---------------------|---------------------|
| Multiply same base | add |
| Divide same base | subtract |
| Raise to a power | multiply |

---

## Level 3: Products and Quotients Inside a Power

### Law D: Power of a product

```
(a · b)ⁿ = aⁿ · bⁿ
```

Derivation: (ab)³ = (ab)(ab)(ab). By commutativity and associativity, regroup as (a · a · a)(b · b · b) = a³b³.

### Law E: Power of a quotient

```
(a / b)ⁿ = aⁿ / bⁿ        (b ≠ 0)
```

### Which law applies?

| Situation | Rule | Example |
|-----------|------|---------|
| Same base | combine exponents (Laws A, B) | 2³ × 2⁴ = 2⁷ |
| Same exponent | combine bases (Laws D, E) | 2³ × 5³ = 10³ |
| Different base **and** different exponent | no simplification | 2³ × 5⁴ stays as it is |

---

## Level 4: Negative Exponents

```
b⁻ⁿ = 1 / bⁿ        (b ≠ 0)
```

This is not an arbitrary rule. It is the only definition that keeps Laws A to C true. Using Law A:

```
bⁿ × b⁻ⁿ = bⁿ⁻ⁿ = b⁰ = 1      so      b⁻ⁿ must be the reciprocal of bⁿ
```

Consequences:

- 2⁻³ = 1/8 and 10⁻² = 0.01
- (a/b)⁻ⁿ = (b/a)ⁿ
- Law B becomes a special case of Law A: bᵐ / bⁿ = bᵐ × b⁻ⁿ = bᵐ⁻ⁿ
- Laws A to E all remain valid for negative integer exponents

---

## Level 5: Rational Exponents

The n-th root is defined as a fractional power:

```
b^(1/n) = ⁿ√b
```

This is forced by Law C: (b^(1/n))ⁿ = b^((1/n) · n) = b¹ = b, which is exactly what an n-th root means.

For integers m and n > 0:

```
b^(m/n) = (b^(1/n))ᵐ = (bᵐ)^(1/n)
```

Example: 8^(2/3) = (∛8)² = 2² = 4.

**Restriction.** For general rational exponents, require **b > 0**. With negative bases the result depends on how the fraction is written: (−8)^(1/3) = −2 as a real cube root, yet an even root of a negative number is not real, and equal fractions such as 1/3 and 2/6 would behave inconsistently.

---

## Level 6: Real Exponents and Function Behavior

For b > 0, bˣ is defined for every real x as the limit of bʳ over rationals r approaching x. **Laws A to E hold for all real exponents** when b > 0.

Properties of f(x) = bˣ, with b > 0 and b ≠ 1:

| Property | Statement |
|----------|-----------|
| Always positive | bˣ > 0 for every real x |
| Passes through (0, 1) | b⁰ = 1 |
| Increasing if b > 1 | x < y ⟹ bˣ < bʸ |
| Decreasing if 0 < b < 1 | x < y ⟹ bˣ > bʸ |
| One-to-one | bˣ = bʸ ⟹ x = y |
| Continuous | no jumps or gaps |
| Horizontal asymptote | y = 0 (as x → −∞ for b > 1, as x → +∞ for 0 < b < 1) |
| Reflection | b⁻ˣ = (1/b)ˣ, so the graph for 1/b mirrors the graph for b |

The one-to-one property is what lets us **solve equations by comparing exponents**: 2ˣ = 32 = 2⁵ gives x = 5. It is also the property that makes logarithms possible.

---

## Level 7: The Natural Exponential and Change of Base

The special base **e ≈ 2.71828** gives eˣ (also exp(x)). Its derivative equals itself: d/dx eˣ = eˣ.

Every exponential function can be written with base e:

```
bˣ = e^(x · ln b)
```

Therefore d/dx bˣ = (ln b) · bˣ.

Converting between bases of exponentials:

```
bˣ = c^(x · log_c b)
```

Practical consequences:

- 4ⁿ = 2²ⁿ and 8ⁿ = 2³ⁿ
- Changing the base of an exponential changes the **rate of growth**, not just a constant factor. The contrast with logarithms (where the base only changes a constant factor) is important in complexity analysis.

---

## Level 8: Growth and Sums

### Constant ratio

For f(x) = bˣ, the ratio f(x + 1) / f(x) = b for every x. This is the defining feature of exponential growth. For b = 2 this gives 2ⁿ⁺¹ = 2 · 2ⁿ: **adding one to the exponent doubles the value**.

### Geometric sum

```
1 + 2 + 4 + … + 2ʰ = 2ʰ⁺¹ − 1
```

Derivation: let S = 1 + 2 + … + 2ʰ. Then 2S = 2 + 4 + … + 2ʰ⁺¹. Subtracting, 2S − S = 2ʰ⁺¹ − 1.

General form, for b ≠ 1:

```
1 + b + b² + … + bʰ = (bʰ⁺¹ − 1) / (b − 1)
```

Application: a completely filled binary tree with levels 0 to h has 2ʰ⁺¹ − 1 nodes.

### Exponentials dominate polynomials

For any fixed k and any b > 1:

```
lim (n → ∞)  nᵏ / bⁿ = 0
```

| n | n² | 2ⁿ |
|---|----|----|
| 10 | 100 | 1,024 |
| 20 | 400 | 1,048,576 |
| 30 | 900 | 1,073,741,824 |
| 40 | 1,600 | 1,099,511,627,776 |

Standard ordering of growth rates:

```
1  <  log n  <  n  <  n log n  <  n²  <  n³  <  2ⁿ  <  n!
```

### Different bases are different growth classes

Because 3ⁿ / 2ⁿ = 1.5ⁿ → ∞, the classes O(2ⁿ) and O(3ⁿ) are different. Also:

- 2ⁿ⁺ᶜ = 2ᶜ · 2ⁿ, so 2ⁿ⁺ᶜ = Θ(2ⁿ) for a constant c
- 2²ⁿ = 4ⁿ is **not** Θ(2ⁿ), since the exponent was multiplied, not shifted

---

## Level 9: Advanced Cases and Pitfalls

### Towers are evaluated from the top

```
a^b^c = a^(b^c)          not (aᵇ)ᶜ
2^3^2 = 2⁹ = 512         while (2³)² = 64
```

Note that (bᵐ)ⁿ = b^(m·n), but the tower b^(mⁿ) is a different quantity.

### Double exponentials

2^(2ⁿ) grows far faster than 2ⁿ. For n = 5, 2ⁿ = 32 but 2^(2ⁿ) = 4,294,967,296.

### Precedence and signs

```
−2² = −4          (negation applies after the power)
(−2)² = 4
```

### Common mistakes

| Wrong | Correct |
|-------|---------|
| (a + b)ⁿ = aⁿ + bⁿ | (a + b)² = a² + 2ab + b² |
| aᵐ × bⁿ = (ab)ᵐ⁺ⁿ | no simplification when both base and exponent differ |
| bᵐ + bⁿ = bᵐ⁺ⁿ | bᵐ × bⁿ = bᵐ⁺ⁿ, while 2ⁿ + 2ⁿ = 2ⁿ⁺¹ |
| (bᵐ)ⁿ = bᵐ⁺ⁿ | (bᵐ)ⁿ = bᵐⁿ |
| b⁰ = 0 | b⁰ = 1 for b ≠ 0 |

### Computing in C++

- **Overflow.** In a signed 64-bit integer, 2⁶³ overflows, and signed overflow is undefined behavior in C++. Check ranges before multiplying.
- **Floating point.** `std::pow` returns a floating-point result that can be inexact for large integer powers, so do not use it for exact integer arithmetic.
- **Modular exponentiation.** Large powers are often needed modulo m. Use (x · y) mod m = ((x mod m) · (y mod m)) mod m together with exponentiation by squaring. This is developed in the modular-arithmetic topic.

---

## Summary

| # | Property | Level |
|---|----------|-------|
| 1 | b¹ = b, b⁰ = 1, 1ⁿ = 1 | 1 |
| 2 | bᵐ × bⁿ = bᵐ⁺ⁿ | 2 |
| 3 | bᵐ / bⁿ = bᵐ⁻ⁿ | 2 |
| 4 | (bᵐ)ⁿ = bᵐⁿ | 2 |
| 5 | (ab)ⁿ = aⁿbⁿ and (a/b)ⁿ = aⁿ/bⁿ | 3 |
| 6 | b⁻ⁿ = 1/bⁿ | 4 |
| 7 | b^(m/n) = (ⁿ√b)ᵐ for b > 0 | 5 |
| 8 | bˣ > 0, monotonic, one-to-one | 6 |
| 9 | bˣ = e^(x ln b) | 7 |
| 10 | 1 + 2 + … + 2ʰ = 2ʰ⁺¹ − 1 | 8 |
| 11 | nᵏ grows slower than bⁿ for b > 1 | 8 |
| 12 | Towers evaluate from the top | 9 |

## Verify the Laws in C++

```cpp
#include <cassert>
#include <cmath>
#include <iostream>

// Relative comparison for floating-point values
bool close(double x, double y) {
    return std::fabs(x - y) <= 1e-9 * std::fabs(y);
}

int main() {
    double a = 3.0, b = 5.0, m = 4.0, n = 2.5;

    assert(close(std::pow(a, m) * std::pow(a, n), std::pow(a, m + n)));   // Law A
    assert(close(std::pow(a, m) / std::pow(a, n), std::pow(a, m - n)));   // Law B
    assert(close(std::pow(std::pow(a, m), n),     std::pow(a, m * n)));   // Law C
    assert(close(std::pow(a * b, n), std::pow(a, n) * std::pow(b, n)));   // Law D
    assert(close(std::pow(a, -n),    1.0 / std::pow(a, n)));              // negative exponent
    assert(close(std::pow(a, 0.5),   std::sqrt(a)));                      // rational exponent
    assert(close(std::pow(a, n),     std::exp(n * std::log(a))));         // change to base e

    std::cout << "All exponent properties verified.\n";
    return 0;
}
```

## See Also

- [definitions.md](definitions.md): definitions of exponentiation
- [mathematical-examples.md](mathematical-examples.md): worked examples
- [computational-applications.md](computational-applications.md): use in algorithms
- [../02-logarithms/properties.md](../02-logarithms/properties.md): the matching properties of the inverse operation
