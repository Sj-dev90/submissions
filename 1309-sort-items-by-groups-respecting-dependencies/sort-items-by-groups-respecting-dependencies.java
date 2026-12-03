class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }
        int totalGroups = groupId;
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];
        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[totalGroups];
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree, totalGroups);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }
        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree, n);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }
        List<List<Integer>> groupedItems = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                result[idx++] = item;
            }
        }
        return result;
    }
    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order.size() == count ? order : new ArrayList<>();
    }
}