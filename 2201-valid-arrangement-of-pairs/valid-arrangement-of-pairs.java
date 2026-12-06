class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>(); // out - in
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }
        int start = pairs[0][0];
        for (var e : deg.entrySet()) {
            if (e.getValue() == 1) { start = e.getKey(); break; }
        }
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            Deque<Integer> nb = adj.get(stack.peek());
            if (nb != null && !nb.isEmpty()) stack.push(nb.poll());
            else path.add(stack.pop());
        }
        Collections.reverse(path);
        int[][] res = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }
        return res;
    }
}