package io.github.spannm.leetcode.lc0.lc0100;

import io.github.spannm.leetcode.LeetcodeProblem;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Set;

class Problem0150 extends LeetcodeProblem {

    @SuppressWarnings("PMD.UnusedAssignment")
    int evalRPN(String[] _tokens) {
        Set<String> operators = Set.of("+", "-", "*", "/");
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : _tokens) {
            if (operators.contains(token)) {
                int secondNum = stack.pop();
                int firstNum = stack.pop();
                int result = switch (token) {
                    case "+" -> firstNum + secondNum;
                    case "-" -> firstNum - secondNum;
                    case "*" -> firstNum * secondNum;
                    default -> firstNum / secondNum;
                };
                stack.push(result);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        Integer result = stack.pop();

        operators = null;
        stack = null;

        return result;
    }

}
