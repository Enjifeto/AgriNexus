# Logarithmic Identities

A reference for the identities of logarithms, each with a short derivation, a numeric example, and the ways it is used. The identities are ordered from the most basic to the most specialized. For the reasoning behind the whole system see [properties.md](properties.md).

**Conditions.** Throughout, the base satisfies b > 0 and b ≠ 1 (likewise for a and c), and every argument is positive.

Every identity comes from one fact: **log_b(x) = y means bʸ = x**. To prove an identity, set u = log_b(x), v = log_b(y), so x = bᵘ and y = bᵛ, and use the exponent laws.

| Section | Topic |
|---------|-------|
| 1 | Fundamental identities |
| 2 | Product, quotient and power |
| 3 | Change of base |
| 4 | Derived identities |
| 5 | Converting between logarithmic and exponential form |
| 6 | Expanding and condensing |
| 7 | Solving logarithmic and exponential equations |
| 8 | Identities used in algorithm analysis |
| 9 | Integer (floor and ceiling) identities |
| 10 | Expressions that are not identities |
| 11 | Practice problems and answers |
| 12 | Quick reference |

---

## 1. Fundamental Identities

| Identity | Example |
|----------|---------|
| log_b(1) = 0 | log₇(1) = 0 |
| log_b(b) = 1 | log₅(5) = 1 |
| log_b(bˣ) = x | log₂(2¹⁰) = 10 |
| b^(log_b x) = x | 3^(log₃ 20) = 20 |

The last two say that logarithms and exponentials undo each other.

---

## 2. Product, Quotient and Power

### Product

```
log_b(x · y) = log_b(x) + log_b(y)
```

Proof: xy = bᵘ · bᵛ = bᵘ⁺ᵛ.
Example: log₂(8 · 16) = 3 + 4 = 7, and 8 · 16 = 128 = 2⁷.

### Quotient

```
log_b(x / y) = log_b(x) − log_b(y)
```

Proof: x / y = bᵘ / bᵛ = bᵘ⁻ᵛ.
Example: log₂(64 / 4) = 6 − 2 = 4, and 64 / 4 = 16 = 2⁴.

### Power

```
log_b(xᵏ) = k · log_b(x)
```

Proof: xᵏ = (bᵘ)ᵏ = bᵘᵏ.
Example: log₂(8⁴) = 4 · 3 = 12, and 8⁴ = 4096 = 2¹².

### Consequences

| Identity | Derivation | Example |
|----------|------------|---------|
| log_b(1/x) = −log_b(x) | quotient rule with numerator 1 | log₂(1/8) = −3 |
| log_b(ⁿ√x) = (1/n) · log_b(x) | power rule with k = 1/n | log₂(√32) = 5/2 |
| log_b(x₁x₂…xₙ) = Σ log_b(xᵢ) | product rule repeated | log₁₀(2 · 5) = log₁₀ 2 + log₁₀ 5 = 1 |
| log₂(2x) = 1 + log₂(x) | product rule | log₂(2 · 1000) = 1 + log₂ 1000 |

---

## 3. Change of Base

```
log_b(x) = log_c(x) / log_c(b)
```

Proof: let y = log_b(x), so bʸ = x. Take log_c of both sides: y · log_c(b) = log_c(x).

**Numeric example.** log₂(10) = log₁₀(10) / log₁₀(2) = 1 / 0.30103 ≈ 3.3219.

| Common conversion | Value |
|-------------------|-------|
| log₂(x) = ln(x) / ln(2) | ≈ 1.4427 · ln(x) |
| log₂(x) = log₁₀(x) / log₁₀(2) | ≈ 3.3219 · log₁₀(x) |
| log₁₀(x) = log₂(x) / log₂(10) | ≈ 0.30103 · log₂(x) |

Consequence for algorithms: changing the base multiplies the logarithm by a constant, so O(log₂ n) = O(log₁₀ n) = O(ln n).

---

## 4. Derived Identities

| Identity | Proof idea | Example |
|----------|-----------|---------|
| log_b(a) = 1 / log_a(b) | change of base with c = a | log₄(2) = 1 / log₂(4) = 1/2 |
| log_a(b) · log_b(c) = log_a(c) | change of base | log₂(3) · log₃(8) = log₂(8) = 3 |
| log_(bᵏ)(x) = (1/k) · log_b(x) | change of base | log₈(32) = log₂(32) / log₂(8) = 5/3 |
| log_(1/b)(x) = −log_b(x) | change of base with 1/b | log_(1/2)(8) = −3 |
| a^(log_b c) = c^(log_b a) | take log_b of both sides | 9^(log₃ 5) = 5^(log₃ 9) = 5² = 25 |

**Proof of the last row.** Apply log_b to each side. The left side gives log_b(c) · log_b(a). The right side gives log_b(a) · log_b(c). The two are equal, so the original expressions are equal.

**Example of the last row.** 9^(log₃ 5) = (3²)^(log₃ 5) = 3^(2 · log₃ 5) = 3^(log₃ 25) = 25.

---

## 5. Converting Between Logarithmic and Exponential Form

| Logarithmic form | Exponential form |
|------------------|------------------|
| log₂(32) = 5 | 2⁵ = 32 |
| log₁₀(0.001) = −3 | 10⁻³ = 0.001 |
| log₉(3) = 1/2 | 9^(1/2) = 3 |
| log_b(x) = y | bʸ = x |

This conversion is the main way to solve an equation with one logarithm: rewrite it in exponential form.

**Example.** log₃(2x + 1) = 2 becomes 2x + 1 = 3² = 9, so x = 4.

---

## 6. Expanding and Condensing

**Expanding** writes one logarithm as a sum of simple ones. **Condensing** does the reverse.

**Example 6.1: expand.**

```
log₂(8x³ / y) = log₂ 8 + 3·log₂ x − log₂ y = 3 + 3·log₂ x − log₂ y
```

**Example 6.2: expand.**

```
log₂(x³y / z²) = 3·log₂ x + log₂ y − 2·log₂ z
```

**Example 6.3: condense.**

```
2·log₃ x + log₃ y − 1 = log₃ x² + log₃ y − log₃ 3 = log₃(x²y / 3)
```

**Example 6.4: use known values.** If log_b 2 = 0.3 and log_b 3 = 0.48:

| Quantity | Calculation | Value |
|----------|-------------|-------|
| log_b 12 | 2 · log_b 2 + log_b 3 = 0.6 + 0.48 | 1.08 |
| log_b 6 | log_b 2 + log_b 3 | 0.78 |
| log_b 1.5 | log_b 3 − log_b 2 | 0.18 |

---

## 7. Solving Equations

**Example 7.1.** log₂(x) + log₂(x − 2) = 3.
Combine: log₂(x(x − 2)) = 3, so x(x − 2) = 2³ = 8 and x² − 2x − 8 = 0, giving x = 4 or x = −2.
The argument of a logarithm must be positive, so x = −2 is rejected. **x = 4.**
Check: log₂ 4 + log₂ 2 = 2 + 1 = 3 ✓.

**Example 7.2.** log₃(x) + log₃(x + 6) = 3.
x(x + 6) = 27, so x² + 6x − 27 = 0 and x = 3 or x = −9. Reject −9. **x = 3.**
Check: log₃ 3 + log₃ 9 = 1 + 2 = 3 ✓.

**Example 7.3.** 2ˣ = 7.
Take log₂ of both sides: x = log₂ 7 = ln 7 / ln 2 ≈ 2.807.

**Example 7.4.** 5ˣ = 3^(x+1).
Take natural logs: x · ln 5 = (x + 1) · ln 3. Then x(ln 5 − ln 3) = ln 3, so x = ln 3 / ln(5/3) ≈ 2.151.

**Example 7.5.** log_x(81) = 4.
Convert to exponential form: x⁴ = 81, so x = 3 (the base must be positive).

**Always check the solution** in the original equation: combining logarithms can introduce values that make an argument zero or negative.

---

## 8. Identities Used in Algorithm Analysis

| Identity | Use |
|----------|-----|
| 2^(log₂ n) = n | undoing a logarithm, for example counting leaves of a tree |
| log₂(n²) = 2 · log₂ n | O(log n²) = O(log n) |
| log₂(n / 2) = log₂ n − 1 | each halving removes one from the logarithm |
| log₂(2ⁿ) = n | log of an exponential is linear |
| 4^(log₂ n) = n² | 4^(log₂ n) = 2^(2 log₂ n) |
| 3^(log₂ n) = n^(log₂ 3) ≈ n^1.585 | leaves in a recursion that makes 3 calls on half-size inputs |
| log₂(n log₂ n) = log₂ n + log₂ log₂ n | log of a product |
| log(n!) = Σ log i = Θ(n log n) | sorting lower bound |
| 1 + 1/2 + … + 1/n = Θ(log n) | harmonic sums |

**Example: counting leaves.** Merge sort has 2^(log₂ n) = n leaves, one per element.

**Example: Karatsuba multiplication** makes 3 recursive calls on half-size numbers, so it has 3^(log₂ n) = n^(log₂ 3) ≈ n^1.585 leaves, which explains its running time.

**Proof sketch for log(n!) = Θ(n log n).**
Upper bound: n! ≤ nⁿ, so log(n!) ≤ n log n.
Lower bound: at least n/2 of the factors in n! are at least n/2, so n! ≥ (n/2)^(n/2) and log(n!) ≥ (n/2) log(n/2).

---

## 9. Integer Identities (Floor and Ceiling)

For positive integers n:

| Identity | Meaning |
|----------|---------|
| ⌊log₂ ⌊n/2⌋⌋ = ⌊log₂ n⌋ − 1  (n ≥ 2) | each integer halving removes one |
| ⌈log₂ n⌉ = ⌊log₂(n − 1)⌋ + 1  (n ≥ 2) | converts between ceiling and floor |
| ⌊log₂ n⌋ + 1 | number of bits of n |
| ⌊log_b n⌋ + 1 | number of digits of n in base b |
| ⌈log₂(n + 1)⌉ | number of bits of n (equivalent form) |
| ⌊log₂ n⌋ = ⌈log₂ n⌉ exactly when n is a power of two | |

**Examples.**

| n | ⌊log₂ n⌋ | ⌈log₂ n⌉ | ⌊log₂(n − 1)⌋ + 1 |
|---|----------|----------|-------------------|
| 2 | 1 | 1 | 1 |
| 5 | 2 | 3 | 3 |
| 8 | 3 | 3 | 3 |
| 1000 | 9 | 10 | 10 |

### Verifying the integer identities in C++

This program checks the identities for every n up to one million by comparing them with exact integer halving loops (no floating point).

```cpp
#include <iostream>
using namespace std;

int floorLog2(unsigned long long n) { int s = 0; while (n > 1) { n /= 2;       ++s; } return s; }
int ceilLog2 (unsigned long long n) { int s = 0; while (n > 1) { n = (n + 1) / 2; ++s; } return s; }

int main() {
    bool ok = true;
    for (unsigned long long n = 2; n <= 1000000; ++n) {
        if (floorLog2(n / 2) != floorLog2(n) - 1) ok = false;          // halving removes one
        if (ceilLog2(n) != floorLog2(n - 1) + 1)  ok = false;          // ceiling from floor
        if (ceilLog2(n + 1) != floorLog2(n) + 1)  ok = false;          // bit length of n
    }
    cout << (ok ? "All integer identities hold for 2 <= n <= 1000000" : "Some identity failed") << '\n';
    return 0;
}
```

---

## 10. Expressions That Are Not Identities

| Wrong | Correct |
|-------|---------|
| log(x + y) = log x + log y | log(xy) = log x + log y. There is no simple formula for log(x + y). |
| log(x) · log(y) = log(xy) | log(x) + log(y) = log(xy) |
| log(x) / log(y) = log(x / y) | log(x) / log(y) = log_y(x) |
| (log x)ᵏ = k · log x | log(xᵏ) = k · log x, while (log x)ᵏ is a different quantity |
| log(x − y) = log x − log y | log(x / y) = log x − log y |
| log_b(0) = 0 | log_b(0) is undefined |
| log_b(−x) = −log_b(x) | log_b of a negative number is undefined over the reals |

**Counterexample for the first row.** log₁₀(10 + 90) = log₁₀ 100 = 2, but log₁₀ 10 + log₁₀ 90 ≈ 1 + 1.954 = 2.954.

---

## 11. Practice Problems

1. Evaluate log₂ 64, log₃ 81, log₁₀ 0.001, log₂(1/8), log₄ 8 and log_(1/2) 8.
2. Expand log₂(x³y / z²).
3. Condense log 5 + log 4 − log 2 (base 10).
4. Solve log₂ x = 4 + log₂ 3.
5. Solve log₃ x + log₃(x + 6) = 3.
6. Evaluate log₈ 32 using change of base.
7. Given log_b 2 = 0.3 and log_b 3 = 0.48, find log_b 12.
8. How many bits are needed to store the number 10⁹?
9. A binary search over 10⁹ sorted elements takes at most how many probes?
10. Show that 9^(log₃ 5) = 25.
11. Simplify 2^(log₂ n + 1) and 4^(log₂ n).
12. Solve 2ˣ = 3^(x−1).

### Answers

1. 6, 4, −3, −3, 3/2 (log₂ 8 / log₂ 4), and −3.
2. 3 log₂ x + log₂ y − 2 log₂ z.
3. log(5 · 4 / 2) = log 10 = 1.
4. log₂ x = log₂ 16 + log₂ 3 = log₂ 48, so x = 48.
5. x(x + 6) = 27, so x = 3 (reject −9).
6. log₂ 32 / log₂ 8 = 5/3.
7. 2 · 0.3 + 0.48 = 1.08.
8. ⌊log₂ 10⁹⌋ + 1 = 29 + 1 = 30 bits, since log₂ 10⁹ ≈ 29.897.
9. ⌊log₂ 10⁹⌋ + 1 = 30 probes.
10. 9^(log₃ 5) = 3^(2 log₃ 5) = 3^(log₃ 25) = 25.
11. 2^(log₂ n + 1) = 2 · 2^(log₂ n) = 2n, and 4^(log₂ n) = 2^(2 log₂ n) = n².
12. x ln 2 = (x − 1) ln 3, so x(ln 3 − ln 2) = ln 3 and x = ln 3 / ln 1.5 ≈ 2.710.

---

## 12. Quick Reference

| Identity | Formula |
|----------|---------|
| Log of one | log_b 1 = 0 |
| Log of the base | log_b b = 1 |
| Inverse | log_b(bˣ) = x and b^(log_b x) = x |
| Product | log_b(xy) = log_b x + log_b y |
| Quotient | log_b(x/y) = log_b x − log_b y |
| Power | log_b(xᵏ) = k · log_b x |
| Reciprocal | log_b(1/x) = −log_b x |
| Root | log_b(ⁿ√x) = (1/n) · log_b x |
| Change of base | log_b x = log_c x / log_c b |
| Reciprocal bases | log_b a = 1 / log_a b |
| Chain | log_a b · log_b c = log_a c |
| Base power | log_(bᵏ) x = (1/k) · log_b x |
| Swap | a^(log_b c) = c^(log_b a) |
| Floor and ceiling | ⌈log₂ n⌉ = ⌊log₂(n − 1)⌋ + 1 for n ≥ 2 |

## See Also

- [definitions.md](definitions.md): definitions
- [properties.md](properties.md): the reasoning behind these identities
- [logarithms-in-algorithms.md](logarithms-in-algorithms.md): applications in algorithms
- [../01-exponents/mathematical-examples.md](../01-exponents/mathematical-examples.md): worked examples for the inverse operation
