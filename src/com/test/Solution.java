package com.test;

// you can also use imports, for example:
// import java.util.*;

// you can write to stdout for debugging purposes, e.g.
// System.out.println("this is a debug message");

class Solution {
    public String solution(String S) {
        // Implement your solution here
        String result = S.replace("minus", "-").replace("plus", "+");
        return result;
    }
}