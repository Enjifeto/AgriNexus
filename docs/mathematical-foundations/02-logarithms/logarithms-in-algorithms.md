# Logarithms: Applications in Algorithms

This file shows where logarithms appear in data structures and algorithms, and how to implement and measure them in C++. Every program below was compiled with `g++ -std=c++17 -Wall` and run, and the outputs shown are the real outputs.

The central idea: **if each step reduces the remaining problem by a constant factor, the number of steps is a logarithm.** With N elements halved each step, N / 2ᵏ = 1 gives k = log₂ N.

| Application | Where the logarithm comes from | Section |
|-------------|-------------------------------|---------|
| Integer logarithms, bits, digits | number of halvings or divisions | 1 |
| Floating-point pitfalls | `log` returns approximate values | 2 |
| Binary search | range halves each probe | 3 |
| Binary search on the answer | halving a numeric range | 4 |
| Binary trees and heaps | height of a balanced tree | 5 |
| Divide and conquer (merge sort) | number of recursion levels | 6 |
| Other algorithms | doubling, Euclid, sorting bounds | 7 |

---

## 1. Integer Logarithms, Bits and Digits

The exact integer logarithms are computed by counting divisions, with no floating point:

- **⌊log₂ n⌋**: halve with integer division until reaching 1
- **⌈log₂ n⌉**: halve rounding up
- **bit length** of n: ⌊log₂ n⌋ + 1
- **digit count** in base b: divide by b until 0

```cpp
#include <iostream>
#include <iomanip>
using namespace std;

// floor(log2(n)) for n >= 1: how many times n can be halved before reaching 1.
int floorLog2(unsigned long long n) {
    int steps = 0;
    while (n > 1) {
        n /= 2;
        ++steps;
    }
    return steps;
}

// ceil(log2(n)) for n >= 1: halving with rounding up.
int ceilLog2(unsigned long long n) {
    int steps = 0;
    while (n > 1) {
        n = (n + 1) / 2;
        ++steps;
    }
    return steps;
}

// Number of bits needed to write n in binary (n >= 1).
int bitLength(unsigned long long n) {
    return floorLog2(n) + 1;
}

// Number of digits of n in the given base (n >= 1, base >= 2).
int digitCount(unsigned long long n, unsigned int base) {
    int digits = 0;
    while (n > 0) {
        n /= base;
        ++digits;
    }
    return digits;
}

int main() {
    cout << left << setw(8) << "n" << setw(12) << "floorLog2" << setw(12)
         << "ceilLog2" << setw(12) << "bitLength" << setw(10) << "digits10" << '\n';
    for (unsigned long long n : {1ULL, 2ULL, 5ULL, 8ULL, 1000ULL, 1000000ULL})
        cout << setw(8) << n << setw(12) << floorLog2(n) << setw(12) << ceilLog2(n)
             << setw(12) << bitLength(n) << setw(10) << digitCount(n, 10) << '\n';
    return 0;
}
```

Output:

```text
n       floorLog2   ceilLog2    bitLength   digits10  
1       0           0           1           1         
2       1           1           2           1         
5       2           3           3           1         
8       3           3           4           1         
1000    9           10          10          4         
1000000 19          20          20          7         
```

Each function runs in O(log n) time. All of them require n ≥ 1.

In C++20, `std::bit_width(n)` from `<bit>` returns the bit length directly, so ⌊log₂ n⌋ is `std::bit_width(n) - 1` for n ≥ 1. For example `std::bit_width(1000u)` is 10, matching the table.

---

## 2. A Floating-Point Pitfall

`std::log`, `std::log2` and `std::log10` return floating-point approximations. Taking the floor of an approximate result can be off by one exactly when the true value is an integer.

```cpp
#include <cmath>
#include <iomanip>
#include <iostream>
using namespace std;

int main() {
    double viaNatural = log(1000.0) / log(10.0);
    cout << setprecision(17);
    cout << "log(1000) / log(10) = " << viaNatural << '\n';
    cout << "floor of that       = " << static_cast<int>(viaNatural)
         << "   (the true value is 3)\n";
    cout << "log10(1000)         = " << log10(1000.0) << '\n';
    cout << "log2(8)             = " << log2(8.0) << '\n';
    return 0;
}
```

Output:

```text
log(1000) / log(10) = 2.9999999999999996
floor of that       = 2   (the true value is 3)
log10(1000)         = 3
log2(8)             = 3
```

The true value of log₁₀(1000) is exactly 3, but computing it as `log(1000) / log(10)` gives 2.9999999999999996, and converting to an integer yields 2. Rules of thumb:

- For exact integer logarithms, use the integer methods from Section 1.
- If you must use floating point, prefer `std::log2` and `std::log10` over dividing two natural logarithms, and still verify the result with integer arithmetic.
- Never rely on `static_cast<int>(std::log2(n))` for large n without checking.

---

## 3. Binary Search

A sorted array of n elements is searched by examining the middle element and discarding the half that cannot contain the target.

```
n → n/2 → n/4 → … → 1
```

The range sizes reach 1 after about log₂ n steps. The exact worst case for the standard loop is

```
⌊log₂ n⌋ + 1 probes
```

The program searches for every value in the array and for values that are missing, and records the largest number of probes it ever needed.

```cpp
#include <iostream>
#include <iomanip>
#include <vector>
using namespace std;

int floorLog2(unsigned long long n) {
    int steps = 0;
    while (n > 1) { n /= 2; ++steps; }
    return steps;
}

// Returns the index of target, or -1. 'probes' counts the elements examined.
int binarySearch(const vector<int>& a, int target, int& probes) {
    int left = 0, right = static_cast<int>(a.size()) - 1;
    probes = 0;
    while (left <= right) {
        int middle = left + (right - left) / 2;
        ++probes;
        if (a[middle] == target) return middle;
        if (a[middle] < target) left = middle + 1;
        else right = middle - 1;
    }
    return -1;
}

int main() {
    cout << left << setw(12) << "n" << setw(18) << "max probes seen"
         << setw(22) << "floor(log2 n) + 1" << '\n';
    for (int n : {1, 2, 3, 7, 8, 100, 1000, 1000000}) {
        vector<int> a(n);
        for (int i = 0; i < n; ++i) a[i] = 2 * i;       // even numbers 0, 2, 4, ...

        int worst = 0, probes = 0;
        for (int target = -1; target <= 2 * n; ++target) {   // hits and misses
            binarySearch(a, target, probes);
            if (probes > worst) worst = probes;
        }
        cout << setw(12) << n << setw(18) << worst << setw(22) << floorLog2(n) + 1 << '\n';
    }
    return 0;
}
```

Output:

```text
n           max probes seen   floor(log2 n) + 1     
1           1                 1                     
2           2                 2                     
3           2                 2                     
7           3                 3                     
8           4                 4                     
100         7                 7                     
1000        10                10                    
1000000     20                20                    
```

The observed maximum matches ⌊log₂ n⌋ + 1 for every size. A million elements need at most 20 probes.

Note on counting: the code counts **probes** (elements examined). Each probe may use up to two comparisons (`==` and `<`), so a comparison count would be at most twice as large, which does not change the O(log n) class.

---

## 4. Binary Search on the Answer

Binary search does not need an array. It works whenever there is a **monotone predicate**: a yes/no question that is true for all values up to some point and false afterward. Searching the numeric range for that boundary takes log₂(range) steps.

Integer square root: the predicate `mid * mid <= n` is true for every mid up to ⌊√n⌋ and false after it.

```cpp
#include <iostream>
using namespace std;

// Largest r such that r*r <= n, found by binary search on the answer.
// The predicate "mid*mid <= n" is true up to the answer and false after it,
// so the search range halves each step: about log2(n)/2 iterations.
unsigned long long isqrt(unsigned long long n, int& iterations) {
    unsigned long long lo = 0, hi = 4294967295ULL;   // sqrt of any 64-bit value fits in 32 bits
    iterations = 0;
    while (lo < hi) {
        unsigned long long mid = lo + (hi - lo + 1) / 2;
        ++iterations;
        if (mid * mid <= n) lo = mid;
        else hi = mid - 1;
    }
    return lo;
}

int main() {
    for (unsigned long long n : {0ULL, 15ULL, 16ULL, 1000000ULL, 10000000000000000ULL}) {
        int iterations = 0;
        unsigned long long r = isqrt(n, iterations);
        cout << "isqrt(" << n << ") = " << r << "   (" << iterations << " iterations)\n";
    }
    return 0;
}
```

Output:

```text
isqrt(0) = 0   (32 iterations)
isqrt(15) = 3   (32 iterations)
isqrt(16) = 4   (32 iterations)
isqrt(1000000) = 1000   (32 iterations)
isqrt(10000000000000000) = 100000000   (32 iterations)
```

The range [0, 2³² − 1] has 2³² values, so exactly log₂(2³²) = 32 iterations are needed regardless of n. The same pattern solves "smallest capacity that works", "largest value that satisfies a condition" and similar optimization problems.

---

## 5. Binary Trees and Heaps

A completely filled binary tree with levels 0 to h has 2ʰ⁺¹ − 1 nodes. Reversing this relationship with a logarithm gives the height for a given number of nodes:

| Quantity | Formula |
|----------|---------|
| Height of a complete tree with n nodes | ⌊log₂ n⌋ |
| Smallest possible height of any binary tree with n nodes | ⌈log₂(n + 1)⌉ − 1 |
| Depth of node i in an array-stored heap | ⌊log₂(i + 1)⌋ |

In the array layout of a binary heap, the parent of node i is (i − 1) / 2 and its children are 2i + 1 and 2i + 2. Insertion and deletion move along one root-to-leaf path, so they take O(log n).

```cpp
#include <iostream>
using namespace std;

int floorLog2(unsigned long long n) {
    int steps = 0;
    while (n > 1) { n /= 2; ++steps; }
    return steps;
}
int ceilLog2(unsigned long long n) {
    int steps = 0;
    while (n > 1) { n = (n + 1) / 2; ++steps; }
    return steps;
}

// A complete binary tree stored in an array (heap layout):
//   parent(i) = (i - 1) / 2,  children = 2i + 1 and 2i + 2.
// Node i sits at depth floor(log2(i + 1)).
int depthOfNode(unsigned long long i) { return floorLog2(i + 1); }

// Height (edges on the longest root-to-leaf path) of a complete tree with n nodes.
int heightOfCompleteTree(unsigned long long n) { return floorLog2(n); }

// Smallest possible height of any binary tree with n nodes.
int minimumHeight(unsigned long long n) { return ceilLog2(n + 1) - 1; }

int main() {
    cout << "Depth of each node of a 15-node heap (index:depth)\n";
    for (int i = 0; i < 15; ++i)
        cout << i << ':' << depthOfNode(i) << (i == 14 ? '\n' : ' ');
    cout << '\n';

    for (unsigned long long n : {1ULL, 7ULL, 15ULL, 1000ULL, 1000000ULL})
        cout << "n = " << n << ": complete tree height = " << heightOfCompleteTree(n)
             << ", minimum possible height = " << minimumHeight(n) << '\n';
    return 0;
}
```

Output:

```text
Depth of each node of a 15-node heap (index:depth)
0:0 1:1 2:1 3:2 4:2 5:2 6:2 7:3 8:3 9:3 10:3 11:3 12:3 13:3 14:3

n = 1: complete tree height = 0, minimum possible height = 0
n = 7: complete tree height = 2, minimum possible height = 2
n = 15: complete tree height = 3, minimum possible height = 3
n = 1000: complete tree height = 9, minimum possible height = 9
n = 1000000: complete tree height = 19, minimum possible height = 19
```

A tree with a million nodes has height only 19 if it is balanced. Balanced search trees (AVL, red-black) maintain this shape so that search, insertion and deletion cost O(log n).

> The logarithmic guarantee depends on the tree staying balanced. An ordinary binary search tree built from sorted input degenerates into a chain with height n − 1 and O(n) operations.

---

## 6. Divide and Conquer: Merge Sort

Merge sort splits the array in half, sorts both halves recursively, and merges them. The recursion halves the size at each level, so it has ⌈log₂ n⌉ levels. Merging all pieces at one level costs about n, so the total is

```
T(n) = 2T(n/2) + n      →      about n · log₂ n
```

The program instruments merge sort to report the number of recursion levels and the number of comparisons for random data (fixed seed, so the output is reproducible).

```cpp
#include <algorithm>
#include <iomanip>
#include <iostream>
#include <random>
#include <vector>
using namespace std;

int ceilLog2(unsigned long long n) {
    int steps = 0;
    while (n > 1) { n = (n + 1) / 2; ++steps; }
    return steps;
}

struct Stats { unsigned long long comparisons = 0; int maxDepth = 0; };

void mergeSort(vector<int>& a, vector<int>& tmp, int lo, int hi, int depth, Stats& s) {
    s.maxDepth = max(s.maxDepth, depth);
    if (hi - lo <= 1) return;
    int mid = lo + (hi - lo) / 2;
    mergeSort(a, tmp, lo, mid, depth + 1, s);
    mergeSort(a, tmp, mid, hi, depth + 1, s);
    int i = lo, j = mid, k = lo;
    while (i < mid && j < hi) {
        ++s.comparisons;
        tmp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++];
    }
    while (i < mid) tmp[k++] = a[i++];
    while (j < hi)  tmp[k++] = a[j++];
    copy(tmp.begin() + lo, tmp.begin() + hi, a.begin() + lo);
}

int main() {
    mt19937 gen(12345);
    cout << left << setw(10) << "n" << setw(14) << "levels" << setw(14) << "ceil(log2 n)"
         << setw(16) << "comparisons" << setw(16) << "n*ceil(log2 n)" << '\n';
    for (int n : {8, 1000, 100000}) {
        vector<int> a(n), tmp(n);
        for (int& x : a) x = static_cast<int>(gen());
        Stats s;
        mergeSort(a, tmp, 0, n, 0, s);
        cout << setw(10) << n << setw(14) << s.maxDepth << setw(14) << ceilLog2(n)
             << setw(16) << s.comparisons
             << setw(16) << static_cast<unsigned long long>(n) * ceilLog2(n)
             << (is_sorted(a.begin(), a.end()) ? "" : "  NOT SORTED") << '\n';
    }
    return 0;
}
```

Output:

```text
n         levels        ceil(log2 n)  comparisons     n*ceil(log2 n)  
8         3             3             16              24              
1000      10            10            8703            10000           
100000    17            17            1536436         1700000         
```

The recursion depth equals ⌈log₂ n⌉ exactly, and the comparison counts stay below n · ⌈log₂ n⌉.

---

## 7. Other Places Logarithms Appear

- **Fast exponentiation:** the loop in `fastPower` runs once per bit of the exponent, which is ⌊log₂ n⌋ + 1 iterations (see [../01-exponents/computational-applications.md](../01-exponents/computational-applications.md)).
- **Euclid's algorithm:** computing gcd(a, b) takes O(log min(a, b)) division steps.
- **Sorting lower bound:** a comparison sort must distinguish n! orderings, so it needs at least log₂(n!) = Ω(n log n) comparisons in the worst case.
- **Priority queues and balanced trees:** each operation follows one path of length O(log n).
- **Doubling then halving:** to search an unbounded sorted sequence, double an index (1, 2, 4, 8, …) until passing the target, then binary search inside the last range. This takes O(log p), where p is the position of the target.
- **Number representation:** writing n in base b needs ⌊log_b n⌋ + 1 digits, so storing or printing a number costs time proportional to its logarithm.

---

## 8. Experiments to Add to the Repository

Suggested files in `src/chapter01-foundations/logarithms/`:

| File | Measures | Theory to compare against |
|------|----------|---------------------------|
| `repeated_halving.cpp` | divisions to reach 1 | ⌊log₂ n⌋ (and ⌈log₂ n⌉ when rounding up) |
| `binary_search.cpp` | probes, worst case over all targets | ⌊log₂ n⌋ + 1 |
| `logarithm_experiments.cpp` | all of the above for sizes from 1 to 10⁶, plus merge-sort levels | table of predicted and actual counts |

Record the predicted value and the measured operation count side by side. Count operations rather than time: counts are exact and reproducible, while timings of such short runs are dominated by noise.

---

## 9. Checklist

- Identify what shrinks and by what factor. A constant factor per step means a logarithm.
- Use integer arithmetic for exact logarithms and bit lengths.
- Remember that O(log n) for trees assumes balance.
- The base of the logarithm does not matter for the complexity class, only for the constant.
- Use binary search on any monotone predicate, not only on arrays.

## See Also

- [definitions.md](definitions.md): definitions of logarithms
- [properties.md](properties.md): properties used in the derivations above
- [logarithmic-identities.md](logarithmic-identities.md): identity reference
- [../01-exponents/computational-applications.md](../01-exponents/computational-applications.md): the inverse side, powers and exponential growth
