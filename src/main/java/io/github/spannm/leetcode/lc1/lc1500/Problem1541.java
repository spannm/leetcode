package io.github.spannm.leetcode.lc1.lc1500;

import io.github.spannm.leetcode.LeetcodeProblem;

import java.util.ArrayDeque;
import java.util.Deque;

class Problem1541 extends LeetcodeProblem {

    int minInsertions(String _s) {
        Deque<Character> stack = new ArrayDeque<>();
        int insertionsNeeded = 0;
        for (int i = 0; i < _s.length(); i++) {
            char c = _s.charAt(i);
            if (c == '(') {
                if (stack.isEmpty()) {
                    stack.push(c);
                } else {
                    if (stack.peek() == ')') {

                        insertionsNeeded++;
                        stack.pop();
                        stack.pop();
                        stack.push(c);
                    } else {
                        stack.push(c);
                    }
                }
            } else if (c == ')') {
                if (stack.isEmpty()) {

                    insertionsNeeded++;
                    stack.push('(');
                    stack.push(c);
                } else {
                    if (stack.peek() == ')') {

                        stack.pop();
                        stack.pop();
                    } else {
                        stack.push(c);
                    }
                }
            }
        }
        if (!stack.isEmpty()) {
            while (!stack.isEmpty()) {
                char pop = stack.pop();
                if (pop == '(') {
                    insertionsNeeded += 2;
                } else {
                    insertionsNeeded++;
                    stack.pop();
                }
            }
        }
        return insertionsNeeded;
    }

}
