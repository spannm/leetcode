package io.github.spannm.leetcode.lc0.lc0300;

import io.github.spannm.leetcode.LeetcodeProblem;

import java.util.*;

/**
 * <a href="https://leetcode.com/problems/reconstruct-itinerary/">332. Reconstruct Itinerary</a>.
 */
class Problem0332 extends LeetcodeProblem {

    List<String> findItinerary(List<List<String>> _tickets) {
        Map<String, Queue<String>> flights = new HashMap<>();
        for (List<String> ticket : _tickets) {
            flights.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>())
                .add(ticket.get(1));
        }
        Deque<String> path = new ArrayDeque<>();
        dfs("JFK", flights, path);
        return new ArrayList<>(path);
    }

    static void dfs(String _departure, Map<String, Queue<String>> _flights, Deque<String> _path) {
        Queue<String> arrivals = _flights.get(_departure);
        while (arrivals != null && !arrivals.isEmpty()) {
            dfs(arrivals.poll(), _flights, _path);
        }
        _path.addFirst(_departure);
    }

}
