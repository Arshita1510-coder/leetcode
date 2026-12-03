
class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Step 1: Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create graphs and indegree arrays
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item-level dependency: prev -> i
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group-level dependency
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort of items
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);

        // If cycle exists, return empty array
        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 5: Topological sort of groups
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        // If cycle exists, return empty array
        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 6: Store sorted items according to their groups
        List<List<Integer>> orderedGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            orderedGroups.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            orderedGroups.get(group[item]).add(item);
        }

        // Step 7: Combine groups in topological order
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : orderedGroups.get(g)) {
                result[index] = item;
                index++;
            }
        }

        return result;
    }

    // Kahn's Algorithm (BFS)
    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        // Add all nodes having indegree 0
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            order.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return order;
    }
}
