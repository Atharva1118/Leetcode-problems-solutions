LeetCode 605 – Can Place Flowers

Difficulty: Easy
Topic: Array, Greedy
Language: Java

Problem Link

"LeetCode 605 – Can Place Flowers" (https://leetcode.com/problems/can-place-flowers/)

Problem Statement

You are given an integer array "flowerbed" containing "0"s and "1"s.

- "0" represents an empty plot.
- "1" represents a plot where a flower is already planted.

You are also given an integer "n", representing the number of new flowers you want to plant.

Condition: Flowers cannot be planted in adjacent plots.

Return "true" if all "n" flowers can be planted without violating this rule. Otherwise, return "false".

Examples

Example 1:

Input:

flowerbed = [1,0,0,0,1]
n = 1

Output:

true

Explanation: One flower can be planted in the middle empty plot.

Example 2:

Input:

flowerbed = [1,0,0,0,1]
n = 2

Output:

false

Explanation: Only one flower can be planted without violating the adjacent-flower rule.

Example 3:

Input:

flowerbed = [0,0,0,0,0,1,0,0]
n = 0

Output:

true

Explanation: No new flowers are required.

Approach – Greedy Algorithm

1. First, check whether "n == 0". If true, return "true".
2. Traverse the flowerbed using a "for" loop.
3. Check whether the current position contains "0".
4. Check whether the left and right positions are empty.
5. If both sides are empty (or the current position is at an array boundary), plant a flower.
6. Change the current position from "0" to "1".
7. Decrease "n" by 1.
8. If "n" becomes "0", return "true".
9. If the loop finishes and flowers are still remaining, return "false".

Java Solution

class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        if (n == 0) {
            return true;
        }

        for (int i = 0; i < flowerbed.length; i++) {

            if (flowerbed[i] == 0) {

                if ((i == 0 || flowerbed[i - 1] == 0) &&
                    (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) {

                    flowerbed[i] = 1;
                    n--;

                    if (n == 0) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}

Complexity Analysis

- Time Complexity: O(N) – We traverse the flowerbed array at most once.
- Space Complexity: O(1) – We use constant extra space.

Key Concepts Learned

- Array Traversal
- Greedy Algorithm
- Conditional Statements
- Boundary Checking
- Logical AND ("&&") and OR ("||")

Submission

Platform: LeetCode
Problem Number: 605
Status: Solved in Java
