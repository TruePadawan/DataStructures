void main() {
    graphBFS(getAdjacencyList(), 1);
    graphDFS(getAdjacencyList(), 1);
}

HashMap<Integer, List<Integer>> getAdjacencyList() {
    var adjacencyList = new HashMap<Integer, List<Integer>>();
    adjacencyList.put(1, List.of(9, 6, 5));
    adjacencyList.put(5, List.of(6, 1, 4));
    adjacencyList.put(4, List.of(5, 8, 10, 3));
    adjacencyList.put(8, List.of(4, 2, 10));
    adjacencyList.put(10, List.of(8, 4, 6, 2));
    adjacencyList.put(2, List.of(8, 10, 6, 7));
    adjacencyList.put(7, List.of(2, 6, 3));
    adjacencyList.put(3, List.of(6, 4, 9));
    adjacencyList.put(9, List.of(3, 1, 6));
    adjacencyList.put(6, List.of(1, 5, 10, 2, 7, 3, 9));

    return adjacencyList;
}

void graphBFS(HashMap<Integer, List<Integer>> adjacencyList, int startVertex) {
    var queue = new LinkedList<Integer>();
    if (!adjacencyList.containsKey(startVertex)) {
        System.out.println("Vertex not found");
        return;
    }
    var visitedVertices = new HashSet<Integer>();

    queue.add(startVertex);
    while (!queue.isEmpty()) {

        // Remove the first element from the queue
        var vertex = queue.poll();

        // Ignore visited nodes
        if (visitedVertices.contains(vertex)) continue;

        // Record that we've visited this current node so that we don't visit it again
        visitedVertices.add(vertex);
        System.out.print(vertex + " ");

        queue.addAll(adjacencyList.get(vertex));
    }
    System.out.println();
}

void graphDFS(HashMap<Integer, List<Integer>> adjacencyList, int startVertex) {
    var stack = new Stack<Integer>();
    if (!adjacencyList.containsKey(startVertex)) {
        System.out.println("Vertex not found");
        return;
    }

    var visitedVertices = new HashSet<Integer>();
    stack.push(startVertex);

    while (!stack.isEmpty()) {
        var vertex = stack.pop();

        // Skip nodes that have already been visited
        if (visitedVertices.contains(vertex)) continue;

        visitedVertices.add(vertex);
        System.out.print(vertex + " ");

        // Add adjacent nodes to the stack
        stack.addAll(adjacencyList.get(vertex));
    }
    System.out.println();
}
