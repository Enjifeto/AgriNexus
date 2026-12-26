# Exponents: Mathematical Examples

Worked examples ordered from simple to advanced. Each section names the property it uses (see [properties.md](properties.md)), shows the steps, and ends with a check. Practice problems with answers are at the end.

| Section | Topic | Property used |
|---------|-------|---------------|
| 1 | Evaluating powers | definition, signs |
| 2 | Zero and negative exponents | b⁰ = 1, b⁻ⁿ = 1/bⁿ |
| 3 | Product, quotient and power laws | Laws A, B, C |
| 4 | Simplifying expressions | Laws A to E combined |
| 5 | Same exponent, different bases | Law D |
| 6 | Rational exponents | b^(m/n) |
| 7 | Solving exponential equations | one-to-one property |
| 8 | Growth and decay | exponential models |
| 9 | Comparing large powers | rewriting with a common base or exponent |
| 10 | Geometric sums | 1 + b + … + bʰ |
| 11 | Exponents in computing | counting, memory, trees |
| 12 | Tracing fast exponentiation | squaring and bits |

---

## 1. Evaluating Powers

| Expression | Steps | Value |
|------------|-------|-------|
| 2⁵ | 2 · 2 · 2 · 2 · 2 | 32 |
| 3⁴ | 3 · 3 · 3 · 3 | 81 |
| 5³ | 5 · 5 · 5 | 125 |
| 10⁶ | 1 followed by six zeros | 1,000,000 |
| (−2)³ | (−2)(−2)(−2) = 4 · (−2) | −8 |
| (−2)⁴ | pairs of negatives cancel | 16 |
| 0⁵ | any factor 0 | 0 |

**Watch the parentheses.** −3⁴ means −(3⁴) = −81, while (−3)⁴ = 81. The exponent applies only to what is directly before it.

---

## 2. Zero and Negative Exponents

| Expression | Steps | Value |
|------------|-------|-------|
| 7⁰ | b⁰ = 1 | 1 |
| 2⁻³ | 1 / 2³ | 1/8 |
| 10⁻² | 1 / 10² | 0.01 |
| 5⁻¹ | 1 / 5 | 0.2 |
| (2/3)⁻² | (3/2)² | 9/4 |
| 1 / 4⁻² | 4² | 16 |

**Why (2/3)⁻² = (3/2)².** A negative exponent takes the reciprocal, and the reciprocal of a fraction swaps numerator and denominator.

---

## 3. Product, Quotient and Power Laws

**Example 3.1.** Simplify 2³ · 2⁴.
Same base, so add the exponents: 2³⁺⁴ = 2⁷ = 128.
Check: 8 · 16 = 128 ✓.

**Example 3.2.** Simplify 3⁸ / 3⁵.
Same base, so subtract: 3⁸⁻⁵ = 3³ = 27.
Check: 6561 / 243 = 27 ✓.

**Example 3.3.** Simplify (2³)².
Power of a power, so multiply: 2³·² = 2⁶ = 64.
Check: 8² = 64 ✓.

**Example 3.4.** Simplify (5²)³.
5⁶ = 15,625.

**Example 3.5.** Simplify 2⁷ / 2¹⁰.
2⁷⁻¹⁰ = 2⁻³ = 1/8.
Check: 128 / 1024 = 1/8 ✓.

---

## 4. Simplifying Expressions

**Example 4.1.** Simplify (x³y²)⁴ / (x²y)³.

```
numerator:    (x³y²)⁴ = x¹²y⁸          (Laws C and D)
denominator:  (x²y)³  = x⁶y³
quotient:     x¹²⁻⁶ · y⁸⁻³ = x⁶y⁵      (Law B)
```

**Example 4.2.** Simplify (2⁵ · 4³) / 8².
Write everything with base 2: 4 = 2², 8 = 2³.

```
(2⁵ · (2²)³) / (2³)² = (2⁵ · 2⁶) / 2⁶ = 2¹¹ / 2⁶ = 2⁵ = 32
```

Check: 32 · 64 / 64 = 32 ✓.

**Example 4.3.** Simplify (3x²)³.
Distribute the exponent over each factor: 3³ · (x²)³ = 27x⁶. A common mistake is to forget to cube the 3.

---

## 5. Same Exponent, Different Bases

When the exponents match, combine the bases.

**Example 5.1.** 2³ · 5³ = (2 · 5)³ = 10³ = 1000.

**Example 5.2.** 4⁵ · 25⁵ = (4 · 25)⁵ = 100⁵ = 10¹⁰.

**Example 5.3.** Why 2³ · 5⁴ does not simplify.
The base and the exponent both differ. Compute directly: 8 · 625 = 5000.

---

## 6. Rational Exponents

| Expression | Steps | Value |
|------------|-------|-------|
| 16^(1/4) | fourth root of 16 | 2 |
| 8^(2/3) | (∛8)² = 2² | 4 |
| 4^(3/2) | (√4)³ = 2³ | 8 |
| 32^(3/5) | (⁵√32)³ = 2³ | 8 |
| 27^(−2/3) | 1 / (∛27)² = 1 / 3² | 1/9 |
| 25^(3/2) | (√25)³ = 5³ | 125 |

**Method.** For b^(m/n): take the n-th root first, then raise to the power m. Doing the root first keeps the numbers small.

---

## 7. Solving Exponential Equations

The key tool is the one-to-one property: if bˣ = bʸ with b > 0 and b ≠ 1, then x = y. Rewrite both sides with the same base.

**Example 7.1.** 2ˣ = 64.
64 = 2⁶, so x = 6.

**Example 7.2.** 3^(2x−1) = 81.
81 = 3⁴, so 2x − 1 = 4 and x = 5/2.

**Example 7.3.** 4ˣ = 8.
4 = 2² and 8 = 2³, so 2²ˣ = 2³, 2x = 3 and x = 3/2.

**Example 7.4.** 5ˣ = 1/25.
1/25 = 5⁻², so x = −2.

**Example 7.5.** 2^(x+1) + 2ˣ = 24.
Factor out 2ˣ: 2ˣ · 2 + 2ˣ = 3 · 2ˣ = 24, so 2ˣ = 8 and x = 3.
Check: 2⁴ + 2³ = 16 + 8 = 24 ✓.

**Example 7.6.** 9ˣ − 4 · 3ˣ + 3 = 0.
Note that 9ˣ = (3ˣ)². Let t = 3ˣ:

```
t² − 4t + 3 = 0   →   (t − 1)(t − 3) = 0   →   t = 1 or t = 3
3ˣ = 1 → x = 0        3ˣ = 3 → x = 1
```

Check: x = 0 gives 1 − 4 + 3 = 0 ✓. x = 1 gives 9 − 12 + 3 = 0 ✓.

**When the bases cannot be matched** (for example 2ˣ = 7), the solution needs a logarithm: x = log₂ 7 ≈ 2.807. See [../02-logarithms/logarithmic-identities.md](../02-logarithms/logarithmic-identities.md).

---

## 8. Growth and Decay

**Example 8.1: doubling.** One bacterium doubles every interval. After how many intervals does the population first exceed 1,000,000?
P(t) = 2ᵗ. Since 2¹⁹ = 524,288 and 2²⁰ = 1,048,576, it takes **20 intervals**.

**Example 8.2: compound interest.** 1000 invested at 5% per year grows as A(t) = 1000 · (1.05)ᵗ.
After 10 years: 1000 · 1.05¹⁰ ≈ 1628.89.

**Example 8.3: decay.** A sample of 80 mg loses half of its mass every interval, so m(t) = 80 · (1/2)ᵗ.
After 3 intervals: 80 · (1/2)³ = 80 / 8 = 10 mg.

**Example 8.4: tripling.** How many intervals until 3ⁿ exceeds 10⁶?
3¹² = 531,441 and 3¹³ = 1,594,323, so **13 intervals**.

---

## 9. Comparing Large Powers

Rewrite both quantities with the same base or the same exponent, then compare.

**Example 9.1.** Which is larger: 4¹⁵ or 8¹⁰?
4¹⁵ = (2²)¹⁵ = 2³⁰ and 8¹⁰ = (2³)¹⁰ = 2³⁰. They are **equal**.

**Example 9.2.** Which is larger: 2⁵⁰ or 5²⁰?
Give both the exponent 10: 2⁵⁰ = (2⁵)¹⁰ = 32¹⁰ and 5²⁰ = (5²)¹⁰ = 25¹⁰. Since 32 > 25, **2⁵⁰ is larger**.
Check: 2⁵⁰ = 1,125,899,906,842,624 and 5²⁰ = 95,367,431,640,625 ✓.

**Example 9.3.** Which is larger: 3²⁰ or 2³⁰?
3²⁰ = 3,486,784,401 and 2³⁰ = 1,073,741,824, so **3²⁰ is larger**. A direct method: 3²⁰ = 9¹⁰ and 2³⁰ = 8¹⁰, and 9 > 8.

---

## 10. Geometric Sums

**Example 10.1.** 1 + 2 + 4 + … + 2⁹.
Formula: 2¹⁰ − 1 = **1023**.

**Example 10.2.** 1 + 3 + 9 + 27 + 81.
Formula (b = 3, h = 4): (3⁵ − 1) / (3 − 1) = 242 / 2 = **121**.

**Example 10.3.** Derive the sum again for b = 2 and h = 4.
S = 1 + 2 + 4 + 8 + 16 = 31. Doubling: 2S = 2 + 4 + 8 + 16 + 32 = 62. Then 2S − S = 62 − 31 = 31 = 2⁵ − 1 ✓.

---

## 11. Exponents in Computing

| Question | Reasoning | Answer |
|----------|-----------|--------|
| Binary strings of length 10 | 2¹⁰ | 1,024 |
| Subsets of a 20-element set | 2²⁰ | 1,048,576 |
| Different IPv4 addresses | 32 bits, so 2³² | 4,294,967,296 |
| Largest unsigned 64-bit value | 2⁶⁴ − 1 | 18,446,744,073,709,551,615 |
| Passwords of 8 characters from 62 symbols | 62⁸ | 218,340,105,584,896 |
| Nodes in a full binary tree with levels 0 to 4 | 2⁵ − 1 | 31 |
| Bytes addressable with 32-bit addresses | 2³² | 4 GiB |

**Example 11.1.** How many bits are needed to give distinct codes to 1000 items?
The smallest k with 2ᵏ ≥ 1000 is k = 10, since 2⁹ = 512 < 1000 ≤ 1024 = 2¹⁰. (This is ⌈log₂ 1000⌉.)

---

## 12. Tracing Fast Exponentiation

Compute 3¹³. In binary, 13 = 1101₂. The loop examines the lowest bit of the exponent, multiplies the result by the current base if the bit is 1, then halves the exponent and squares the base.

| Step | Exponent | Low bit | Base | Result after step |
|------|----------|---------|------|-------------------|
| 1 | 13 | 1 | 3 | 1 · 3 = 3 |
| 2 | 6 | 0 | 9 | 3 |
| 3 | 3 | 1 | 81 | 3 · 81 = 243 |
| 4 | 1 | 1 | 6561 | 243 · 6561 = 1,594,323 |

The final exponent is 0, so the answer is **3¹³ = 1,594,323**. This uses 3 squarings and 3 result multiplications (6 in total) instead of 13. It works because 3¹³ = 3⁸ · 3⁴ · 3¹, and the squarings produce 3¹, 3², 3⁴, 3⁸.

**Example 12.1.** How many multiplications does fast exponentiation use for 5¹⁰?
10 = 1010₂, so ⌊log₂ 10⌋ = 3 squarings and popcount(10) = 2 result multiplications: **5 multiplications**. The value is 5¹⁰ = 9,765,625.

---

## Practice Problems

1. Evaluate (−3)⁴ and −3⁴.
2. Simplify 2⁷ / 2¹⁰.
3. Simplify (3x²)³.
4. Evaluate 25^(3/2).
5. Solve 2³ˣ = 1/16.
6. Solve 4ˣ − 6 · 2ˣ + 8 = 0.
7. How many bit strings of length 12 exist?
8. Compute 1 + 2 + 4 + … + 2¹⁴.
9. Which is larger: 4¹⁵ or 8¹⁰?
10. A full binary tree has 127 nodes. How many levels does it have?
11. How many multiplications does fast exponentiation use for 5¹⁰?

### Answers

1. 81 and −81.
2. 2⁻³ = 1/8.
3. 27x⁶.
4. (√25)³ = 125.
5. 1/16 = 2⁻⁴, so 3x = −4 and x = −4/3.
6. Let t = 2ˣ: t² − 6t + 8 = 0, so t = 2 or t = 4, and x = 1 or x = 2.
7. 2¹² = 4096.
8. 2¹⁵ − 1 = 32,767.
9. Equal (both are 2³⁰).
10. 2ʰ⁺¹ − 1 = 127 gives h = 6, so levels 0 to 6: **7 levels**.
11. 5 (3 squarings and 2 result multiplications).

## See Also

- [definitions.md](definitions.md): definitions
- [properties.md](properties.md): the laws used above
- [computational-applications.md](computational-applications.md): exponents in algorithms
- [../02-logarithms/logarithmic-identities.md](../02-logarithms/logarithmic-identities.md): solving equations that need logarithms
