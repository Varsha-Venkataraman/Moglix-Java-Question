# Moglix-Java-Question

# Longest Valid Parentheses – Java

## Problem Description
Given a string containing only opening `(` and closing `)` parentheses, find the length of the longest valid (well-formed) parentheses substring.

## Approach
This problem is solved using a **Stack** data structure.

- Use a Stack to store the indices of parentheses.
- Push the index of every opening bracket.
- Pop an element when a closing bracket is encountered.
- Handle unmatched closing brackets by updating the boundary.
- Calculate the valid substring length and update the maximum length.

## Programming Language
Java

## Data Structures Used
- Stack
- String

## Time and Space Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Sample Test Cases

**Example 1**

Input: `(()`

Output: `2`

**Example 2**

Input: `)()())`

Output: `4`

**Example 3**

Input: `""` (Empty string)

Output: `0`

## How to Run

1. Download the Java source file.
2. Compile using `javac Varsha_V_Moglix_Submission.java`
3. Run using `java Main`
4. Enter the input string when prompted.
