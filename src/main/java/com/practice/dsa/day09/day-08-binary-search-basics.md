# Day 08 — Binary Search Basics

## Core idea
Binary search works on a sorted array/search space by eliminating half the remaining range after each comparison.
- Time: O(log n)
- Iterative space: O(1)
- Safe midpoint: `left + (right - left) / 2`

## Standard binary search
```java
static int binarySearch(int[] arr, int target) {
    int left = 0, right = arr.length - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    return -1;
}
```

## First occurrence
Save the match and continue left.
```java
static int firstOccurrence(int[] arr, int target) {
    int left = 0, right = arr.length - 1, answer = -1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) {
            answer = mid;
            right = mid - 1;
        } else if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    return answer;
}
```

## Last occurrence
Save the match and continue right.
```java
static int lastOccurrence(int[] arr, int target) {
    int left = 0, right = arr.length - 1, answer = -1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) {
            answer = mid;
            left = mid + 1;
        } else if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    return answer;
}
```

## Lower bound
First index where `arr[index] >= target`. Search range is `[0, arr.length)`.
```java
static int lowerBound(int[] arr, int target) {
    int left = 0, right = arr.length;
    while (left < right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] >= target) right = mid;
        else left = mid + 1;
    }
    return left; // arr.length if no qualifying index exists
}
```

## Upper bound
First index where `arr[index] > target`.
```java
static int upperBound(int[] arr, int target) {
    int left = 0, right = arr.length;
    while (left < right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] > target) right = mid;
        else left = mid + 1;
    }
    return left;
}
```

## Example
For `arr = {1, 2, 2, 2, 3, 4, 5}` and `target = 2`:
- First occurrence = 1
- Last occurrence = 3
- Lower bound = 1
- Upper bound = 4
- Count = upper bound - lower bound = 3

```java
int first = lowerBound(arr, target);
int upper = upperBound(arr, target);
int last = upper - 1;
int count = upper - first;
```
Before treating `first` or `last` as an occurrence index, verify `first < arr.length && arr[first] == target`.

## Quick differences
- First occurrence: on match, move left.
- Last occurrence: on match, move right.
- Lower bound: first value >= target.
- Upper bound: first value > target.
- Lower/upper bound return insertion positions; result can equal `arr.length`.

## Practice problems (suggested order)
1. LeetCode 704 — Binary Search
2. LeetCode 35 — Search Insert Position
3. LeetCode 34 — Find First and Last Position of Element in Sorted Array
4. LeetCode 744 — Find Smallest Letter Greater Than Target
5. LeetCode 69 — Sqrt(x)
6. LeetCode 278 — First Bad Version
7. LeetCode 153 — Find Minimum in Rotated Sorted Array

## Git organization
- Repository: `DSA-60-Days-Java`
- Branch: `dsa/day-08-binary-search`
- Package: `com.practice.dsa.day08.binarysearch`

## Day 08 checklist
- [ ] Implement standard binary search without notes.
- [ ] Implement first and last occurrence.
- [ ] Implement lower bound and upper bound.
- [ ] Explain `>= target` versus `> target`.
- [ ] Solve the 7 practice problems.
- [ ] Commit solutions and this note to GitHub.
