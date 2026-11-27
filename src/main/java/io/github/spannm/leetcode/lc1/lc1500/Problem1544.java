package io.github.spannm.leetcode.lc1.lc1500;

import io.github.spannm.leetcode.LeetcodeProblem;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.stream.Collectors;

class Problem1544 extends LeetcodeProblem {

    String makeGood(String _s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < _s.length(); i++) {
            char c = _s.charAt(i);
            if (stack.isEmpty()) {
                stack.addLast(c);
            } else {
                char clc = Character.toLowerCase(c);
                Character pc = stack.peekLast();
                if (Character.toLowerCase(pc) == clc) {
                    if (Character.isLowerCase(pc) && Character.isUpperCase(c)) {
                        stack.removeLast();
                    } else if (Character.isUpperCase(pc) && Character.isLowerCase(c)) {
                        stack.removeLast();
                    } else {
                        stack.addLast(c);
                    }
                } else {
                    stack.addLast(c);
                }
            }
        }
        return stack.stream().map(String::valueOf).collect(Collectors.joining(""));
    }

}
