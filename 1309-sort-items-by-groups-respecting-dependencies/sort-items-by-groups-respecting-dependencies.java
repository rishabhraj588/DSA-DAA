import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give ungrouped items (-1) their own unique group IDs
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        // 2. Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev -> curr
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                // Group dependency: group[prev] -> group[curr]
                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

        // 3. Topological sort for items and for groups
        List<Integer> sortedItems = topoSort(itemGraph, itemInDegree, n);
        if (sortedItems.size() < n) {
            return new int[0]; // Cycle in item dependencies
        }

        List<Integer> sortedGroups = topoSort(groupGraph, groupInDegree, totalGroups);
        if (sortedGroups.size() < totalGroups) {
            return new int[0]; // Cycle in group dependencies
        }

        // 4. Bucket sorted items by their group
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : sortedItems) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 5. Collect final result following sorted group order
        int[] ans = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> itemsInGroup = groupToItems.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    ans[idx++] = item;
                }
            }
        }

        return ans;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}