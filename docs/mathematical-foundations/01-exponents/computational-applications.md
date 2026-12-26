# Exponents: Computational Applications

This file shows where exponents appear in data structures and algorithms, and how to implement and measure them in C++. Every program below was compiled with `g++ -std=c++17 -Wall` and run, and the outputs shown are the real outputs.

| Application | Exponent idea | Section |
|-------------|---------------|---------|
| Subsets, binary strings, brute force | n independent binary choices give 2ⁿ possibilities | 1 |
| Feasibility of exponential algorithms | 2ⁿ outgrows any polynomial | 2 |
| Fast exponentiation | bⁿ built from squarings, using bᵐ · bⁿ = bᵐ⁺ⁿ and (bᵐ)ⁿ = bᵐⁿ | 3 |
| Overflow handling | powers exceed fixed-width integers quickly | 4 |
| Modular exponentiation | squaring combined with reduction mod m | 5 |
| Bit manipulation and hash tables | powers of two and shifts | 6 |
| Dynamic arrays and trees | geometric sums 1 + 2 + … + 2ᵏ = 2ᵏ⁺¹ − 1 | 7 |
| Matrix exponentiation | squaring works for any associative operation | 8 |

---

## 1. Counting Possibilities: Subsets and Binary Strings

Each of n independent positions has two values, so there are

```
2 × 2 × … × 2 = 2ⁿ
```

binary strings of length n. A set of n items has 2ⁿ subsets, because every item is either included or not. A bit mask maps each subset to a number from 0 to 2ⁿ − 1: bit i is 1 when item i is included.

The program below lists the subsets of {a, b, c}, then runs a brute-force subset-sum search on inputs where the target is unreachable, so every subset must be examined.

```cpp
#include <iostream>
#include <vector>
using namespace std;

// Brute force: does any subset of values add up to target?
// Every item is either in or out, so up to 2^n subsets are examined.
bool subsetSum(const vector<int>& values, int target, unsigned long long& examined) {
    int n = static_cast<int>(values.size());
    examined = 0;
    for (unsigned long long mask = 0; mask < (1ULL << n); ++mask) {
        ++examined;
        int sum = 0;
        for (int i = 0; i < n; ++i)
            if (mask & (1ULL << i)) sum += values[i];
        if (sum == target) return true;
    }
    return false;
}

int main() {
    // Each bit of the mask says whether the item at that position is included.
    vector<char> items = {'a', 'b', 'c'};
    int n = static_cast<int>(items.size());
    for (unsigned mask = 0; mask < (1u << n); ++mask) {
        cout << "{ ";
        for (int i = 0; i < n; ++i)
            if (mask & (1u << i)) cout << items[i] << ' ';
        cout << "}\n";
    }

    cout << "\nWorst case: the target can never be reached.\n";
    for (int size : {10, 15, 20}) {
        vector<int> values(size, 2);           // all even, target is odd
        unsigned long long examined = 0;
        bool found = subsetSum(values, 1, examined);
        cout << "n = " << size << ": examined " << examined
             << " subsets, found = " << boolalpha << found << '\n';
    }
    return 0;
}
```

Output:

```text
{ }
{ a }
{ b }
{ a b }
{ c }
{ a c }
{ b c }
{ a b c }

Worst case: the target can never be reached.
n = 10: examined 1024 subsets, found = false
n = 15: examined 32768 subsets, found = false
n = 20: examined 1048576 subsets, found = false
```

The number of subsets examined doubles for each extra item: 2¹⁰ = 1,024, 2¹⁵ = 32,768, 2²⁰ = 1,048,576. Each subset also costs up to n additions, so the real work is O(n · 2ⁿ).

---

## 2. Exponential-Time Algorithms: When Is It Feasible?

An algorithm that examines 2ⁿ cases is called **exponential time**. The table assumes a machine performing 10⁹ simple operations per second and one operation per case. Real costs per case are usually larger, so treat these as optimistic.

| n | 2ⁿ cases | Time at 10⁹ cases/second |
|---|----------|--------------------------|
| 20 | 1,048,576 | about 1 millisecond |
| 30 | 1,073,741,824 | about 1 second |
| 40 | 1,099,511,627,776 | about 18 minutes |
| 50 | 1,125,899,906,842,624 | about 13 days |
| 60 | 1,152,921,504,606,846,976 | about 36 years |

Adding 10 items multiplies the time by 2¹⁰ = 1,024. A faster computer helps very little: a machine 1,000 times faster only lets you handle about 10 more items, because 2¹⁰ ≈ 1,000. This is why exponential-time algorithms are used only for small inputs, or are replaced by pruning, dynamic programming or approximation.

---

## 3. Computing Powers: Simple Versus Fast

### Simple power: n multiplications

```
bⁿ = b · b · … · b      (n factors)
```

This is O(n) multiplications.

### Exponentiation by squaring: O(log n) multiplications

Write the exponent in binary. For example 13 = 1101₂ = 8 + 4 + 1, so by the laws of exponents

```
3¹³ = 3⁸ · 3⁴ · 3¹ = 6561 · 81 · 3 = 1,594,323
```

The values 3¹, 3², 3⁴, 3⁸ are obtained by repeated squaring, since (bᵐ)² = b²ᵐ. Only the powers whose bit is set are multiplied into the result.

The loop processes one bit per iteration:

- it squares the base once per bit except the last, which is **⌊log₂ n⌋** squarings
- it multiplies the result once per set bit, which is the **popcount** of n

Total: ⌊log₂ n⌋ + popcount(n), which is at most 2⌊log₂ n⌋ + 1.

```cpp
#include <iostream>
#include <iomanip>
using namespace std;

struct PowerResult {
    long long value;
    int multiplications;
};

// n multiplications: O(n)
PowerResult simplePower(long long base, unsigned int exponent) {
    PowerResult r{1, 0};
    for (unsigned int i = 0; i < exponent; ++i) {
        r.value *= base;
        ++r.multiplications;
    }
    return r;
}

// Exponentiation by squaring: O(log n) multiplications.
// The base is not squared after the last bit has been used, which avoids
// an unnecessary (and possibly overflowing) multiplication.
PowerResult fastPower(long long base, unsigned int exponent) {
    PowerResult r{1, 0};
    while (exponent > 0) {
        if (exponent & 1) {
            r.value *= base;
            ++r.multiplications;
        }
        exponent >>= 1;
        if (exponent > 0) {
            base *= base;
            ++r.multiplications;
        }
    }
    return r;
}

int main() {
    cout << left << setw(10) << "exponent" << setw(22) << "value (2^n)"
         << setw(10) << "simple" << setw(10) << "fast" << '\n';
    for (unsigned int n : {1u, 2u, 4u, 8u, 16u, 32u, 62u}) {
        PowerResult s = simplePower(2, n);
        PowerResult f = fastPower(2, n);
        cout << setw(10) << n << setw(22) << f.value
             << setw(10) << s.multiplications << setw(10) << f.multiplications
             << (s.value == f.value ? "" : "  MISMATCH") << '\n';
    }
    return 0;
}
```

Output (`simple` and `fast` are multiplication counts):

```text
exponent  value (2^n)           simple    fast      
1         2                     1         1         
2         4                     2         2         
4         16                    4         3         
8         256                   8         4         
16        65536                 16        5         
32        4294967296            32        6         
62        4611686018427387904   62        10        
```

For exponent 62 the simple method needs 62 multiplications and the fast method needs 10. The gap grows rapidly with n.

The fast version deliberately skips the last squaring. Squaring the base one more time than necessary can overflow a signed integer even when the final answer fits, and signed overflow is undefined behavior in C++.

> The complexity O(log n) counts multiplications. It assumes each multiplication takes constant time, which holds for fixed-width integers. With arbitrary-precision numbers the cost of each multiplication grows with the size of the numbers and must be counted as well.

---

## 4. Overflow-Safe Powers

Powers outgrow fixed-width integers quickly: 2⁶³ and 10¹⁹ do not fit in a signed 64-bit `long long`. The check below divides before multiplying, so it never overflows itself. It is written for non-negative values.

```cpp
#include <climits>
#include <iostream>
using namespace std;

// Multiplies two non-negative values; returns false instead of overflowing.
bool checkedMultiply(long long a, long long b, long long& out) {
    if (a != 0 && b > LLONG_MAX / a) return false;
    out = a * b;
    return true;
}

// Computes base^exponent for base >= 0; returns false if the result does not fit.
bool checkedPower(long long base, unsigned int exponent, long long& result) {
    result = 1;
    while (exponent > 0) {
        if (exponent & 1) {
            if (!checkedMultiply(result, base, result)) return false;
        }
        exponent >>= 1;
        if (exponent > 0 && !checkedMultiply(base, base, base)) return false;
    }
    return true;
}

int main() {
    struct Case { long long base; unsigned int exponent; };
    for (Case c : {Case{2, 62}, Case{2, 63}, Case{10, 18}, Case{10, 19}, Case{3, 39}, Case{3, 40}}) {
        long long value = 0;
        if (checkedPower(c.base, c.exponent, value))
            cout << c.base << "^" << c.exponent << " = " << value << '\n';
        else
            cout << c.base << "^" << c.exponent << " overflows long long\n";
    }
    return 0;
}
```

Output:

```text
2^62 = 4611686018427387904
2^63 overflows long long
10^18 = 1000000000000000000
10^19 overflows long long
3^39 = 4052555153018976267
3^40 overflows long long
```

Guidelines:

- Decide the supported range and document it.
- Do not use `std::pow` for exact integer results. It works in floating point and can be inexact for large values.
- When the result must be exact and can be large, use modular arithmetic (Section 5) or an arbitrary-precision library.

---

## 5. Modular Exponentiation

Many problems need bⁿ mod m for huge n: cryptography (RSA), hashing, and counting problems answered "modulo 1,000,000,007". The idea is to reduce modulo m after every multiplication, so numbers never grow beyond m.

It uses the identity (x · y) mod m = ((x mod m) · (y mod m)) mod m. The squaring loop is unchanged, so the cost is still O(log n) multiplications.

```cpp
#include <iostream>
using namespace std;

// base^exponent mod m by repeated squaring: O(log exponent) multiplications.
// Requires m < 2^32 so that the product of two residues fits in 64 bits.
unsigned long long modPow(unsigned long long base, unsigned long long exponent,
                          unsigned long long m) {
    unsigned long long result = 1 % m;
    base %= m;
    while (exponent > 0) {
        if (exponent & 1) result = result * base % m;
        base = base * base % m;
        exponent >>= 1;
    }
    return result;
}

int main() {
    const unsigned long long MOD = 1000000007ULL;   // a prime
    cout << "2^10 mod 1000          = " << modPow(2, 10, 1000) << '\n';
    cout << "2^100 mod 1000000007   = " << modPow(2, 100, MOD) << '\n';
    cout << "2^(10^18) mod 1000000007 = " << modPow(2, 1000000000000000000ULL, MOD) << '\n';

    // Fermat's little theorem: for prime p, a^(p-2) is the inverse of a modulo p.
    unsigned long long inverse = modPow(3, MOD - 2, MOD);
    cout << "inverse of 3 mod p     = " << inverse
         << "  (3 * inverse mod p = " << 3 * inverse % MOD << ")\n";
    return 0;
}
```

Output:

```text
2^10 mod 1000          = 24
2^100 mod 1000000007   = 976371285
2^(10^18) mod 1000000007 = 719476260
inverse of 3 mod p     = 333333336  (3 * inverse mod p = 1)
```

Notes:

- The program computes 2 raised to the power 10¹⁸ with only about 60 iterations.
- The last two lines use Fermat's little theorem: for a prime p and a not divisible by p, a^(p−2) is the modular inverse of a. This is how division is done in modular arithmetic.
- The code requires m < 2³² so that the product of two residues fits in 64 bits. For larger moduli use a 128-bit intermediate type.

---

## 6. Powers of Two and Bit Manipulation

A shift left by k multiplies by 2ᵏ, and a shift right by k divides by 2ᵏ (rounding down). A power of two has exactly one bit set, which leads to some standard tricks:

- n is a power of two if and only if n ≠ 0 and `n & (n - 1)` is 0
- `1ULL << k` computes 2ᵏ without calling a power function
- If the size of a hash table is a power of two, `hash & (size - 1)` equals `hash % size` and avoids a division

```cpp
#include <iostream>
using namespace std;

bool isPowerOfTwo(unsigned long long n) {
    return n != 0 && (n & (n - 1)) == 0;
}

// Smallest power of two that is >= n (for n >= 1 and n <= 2^63).
unsigned long long nextPowerOfTwo(unsigned long long n) {
    if (n <= 1) return 1;
    --n;
    n |= n >> 1;  n |= n >> 2;  n |= n >> 4;
    n |= n >> 8;  n |= n >> 16; n |= n >> 32;
    return n + 1;
}

int main() {
    for (unsigned long long n : {0ULL, 1ULL, 6ULL, 64ULL, 1000ULL, 1024ULL})
        cout << n << " is a power of two: " << boolalpha << isPowerOfTwo(n) << '\n';

    cout << '\n';
    for (unsigned long long n : {1000ULL, 1024ULL, 1025ULL})
        cout << "next power of two >= " << n << " is " << nextPowerOfTwo(n) << '\n';

    // For a power-of-two table size, a bit mask replaces the modulo operation.
    unsigned long long hash = 123456789ULL, size = 1024;
    cout << "\nhash % size        = " << hash % size << '\n';
    cout << "hash & (size - 1)  = " << (hash & (size - 1)) << '\n';
    cout << "1ULL << 20         = " << (1ULL << 20) << "  (2^20)\n";
    return 0;
}
```

Output:

```text
0 is a power of two: false
1 is a power of two: true
6 is a power of two: false
64 is a power of two: true
1000 is a power of two: false
1024 is a power of two: true

next power of two >= 1000 is 1024
next power of two >= 1024 is 1024
next power of two >= 1025 is 2048

hash % size        = 277
hash & (size - 1)  = 277
1ULL << 20         = 1048576  (2^20)
```

Array sizes, buffer capacities and hash table sizes are commonly kept as powers of two for these reasons.

---

## 7. Geometric Sums: Dynamic Arrays and Trees

### Dynamic array doubling

When a dynamic array is full, it allocates twice the capacity and copies every element. The copies over all growth steps form a geometric sum:

```
1 + 2 + 4 + … + 2ᵏ⁻¹ = 2ᵏ − 1
```

If the final size is n, the last growth happens at a size below n, so the total number of copies is less than 2n. Spread over n insertions, that is a constant number of copies per insertion on average, which is why appending is **amortized O(1)**.

```cpp
#include <iostream>
using namespace std;

// Simulates a dynamic array whose capacity doubles when it is full.
// Counts how many element copies the growth operations perform in total.
int main() {
    for (unsigned long long n : {10ULL, 1000ULL, 1000000ULL}) {
        unsigned long long capacity = 1, size = 0, copies = 0;
        for (unsigned long long i = 0; i < n; ++i) {
            if (size == capacity) {
                copies += size;        // copy every element into the new storage
                capacity *= 2;
            }
            ++size;
        }
        cout << "n = " << n << ": copies = " << copies
             << ", copies / n = " << static_cast<double>(copies) / n << '\n';
    }
    return 0;
}
```

Output:

```text
n = 10: copies = 15, copies / n = 1.5
n = 1000: copies = 1023, copies / n = 1.023
n = 1000000: copies = 1048575, copies / n = 1.04858
```

For n = 1,000,000 the total is 1,048,575 = 2²⁰ − 1 copies, about 1.05 per element.

### Binary trees

A completely filled binary tree with levels 0 to h contains

```
1 + 2 + 4 + … + 2ʰ = 2ʰ⁺¹ − 1
```

nodes. The last level alone holds 2ʰ nodes, about half of the whole tree, which is why many tree algorithms spend most of their time near the leaves.

---

## 8. Matrix Exponentiation

Exponentiation by squaring does not depend on the objects being numbers. It only needs an associative multiplication and an identity element. Replacing numbers with matrices gives fast linear recurrences.

The Fibonacci numbers satisfy

```
[1 1]ⁿ   [F(n+1)  F(n)  ]
[1 0]  = [F(n)    F(n-1)]
```

so F(n) can be computed with O(log n) matrix multiplications instead of O(n) additions.

```cpp
#include <array>
#include <iostream>
using namespace std;

using Matrix = array<array<unsigned long long, 2>, 2>;

Matrix multiply(const Matrix& a, const Matrix& b) {
    Matrix c{};
    for (int i = 0; i < 2; ++i)
        for (int j = 0; j < 2; ++j)
            for (int k = 0; k < 2; ++k)
                c[i][j] += a[i][k] * b[k][j];
    return c;
}

// Exponentiation by squaring works for any associative operation, including
// matrix multiplication.
Matrix matrixPower(Matrix base, unsigned int exponent) {
    Matrix result = {{{1, 0}, {0, 1}}};            // identity matrix
    while (exponent > 0) {
        if (exponent & 1) result = multiply(result, base);
        exponent >>= 1;
        if (exponent > 0) base = multiply(base, base);
    }
    return result;
}

// [1 1; 1 0]^n = [F(n+1) F(n); F(n) F(n-1)]
unsigned long long fibonacci(unsigned int n) {
    Matrix m = matrixPower({{{1, 1}, {1, 0}}}, n);
    return m[0][1];
}

int main() {
    for (unsigned int n : {1u, 2u, 10u, 50u, 90u})
        cout << "F(" << n << ") = " << fibonacci(n) << '\n';
    return 0;
}
```

Output:

```text
F(1) = 1
F(2) = 1
F(10) = 55
F(50) = 12586269025
F(90) = 2880067194370816120
```

F(90) is the largest Fibonacci number that fits in a signed 64-bit integer. Beyond that, combine this method with modular arithmetic or big integers.

---

## 9. Experiments to Add to the Repository

Suggested files in `src/chapter01-foundations/exponents/`:

| File | Measures | Theory to compare against |
|------|----------|---------------------------|
| `simple_power.cpp` | multiplications for exponent n | exactly n |
| `fast_power.cpp` | multiplications for exponent n | ⌊log₂ n⌋ + popcount(n) |
| `exponent_experiments.cpp` | both counts for many exponents, plus overflow check | table of predicted and actual counts |

Record the **operation count** and the theoretical prediction side by side. Avoid timing comparisons when the result overflows, or when the run is too short to measure reliably.

---

## 10. Checklist

- State the supported range of base and exponent, and handle overflow explicitly.
- Prefer exponentiation by squaring to repeated multiplication whenever n can be large.
- Use modular arithmetic when only the remainder matters.
- Treat any algorithm that examines 2ⁿ cases as practical only for small n.
- Use bit shifts and masks for powers of two.

## See Also

- [definitions.md](definitions.md): definitions of exponentiation
- [properties.md](properties.md): laws used to derive the algorithms above
- [mathematical-examples.md](mathematical-examples.md): worked examples
- [../02-logarithms/logarithms-in-algorithms.md](../02-logarithms/logarithms-in-algorithms.md): the inverse side, counting halvings and binary search
