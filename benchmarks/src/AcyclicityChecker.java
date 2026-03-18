import java.util.*;
import java.io.*;

/**
 * 5SENG003W - Algorithms Coursework (2025/26)
 * Description: Checking acyclicity of directed graphs
 * * Name: Kodithuwakkuge Chamethya Yasodie
 * IIT NO: 20240064
 * UoW NO: w2119677
 */
public class AcyclicityChecker {

    // --- TASK 2: DATA STRUCTURES ---
    // Adjacency list for standard traversal
    private static Map<Integer, List<Integer>> adj = new HashMap<>();
    // Reverse adjacency list to find 'parents' of a sink in O(1)
    private static Map<Integer, List<Integer>> reverseAdjList = new HashMap<>();
    // Track out-degrees for the Sink Elimination Algorithm
    private static Map<Integer, Integer> outDegrees = new HashMap<>();
    // Set of all vertices currently in the graph
    private static Set<Integer> allVertices = new HashSet<>();

    /**
     * Adds a directed edge from u to v and updates relevant structures.
     */
    public static void addEdge(int u, int v) {
        allVertices.add(u);
        allVertices.add(v);

        adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        adj.computeIfAbsent(v, k -> new ArrayList<>()); // Ensure v exists in map

        reverseAdjList.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        reverseAdjList.computeIfAbsent(u, k -> new ArrayList<>()); // Ensure u exists in map

        outDegrees.put(u, outDegrees.getOrDefault(u, 0) + 1);
        outDegrees.putIfAbsent(v, 0);
    }

    // --- TASK 3: THE PARSER ---
    /**
     * Reads graph edges from a file. Handles both (Header + Edges) and (Edges only).
     */
    public static void loadGraph(String filename) {
        try (Scanner sc = new Scanner(new File(filename))) {
            List<Integer> tokens = new ArrayList<>();
            while (sc.hasNextInt()) {
                tokens.add(sc.nextInt());
            }

            // Robust check: If tokens are odd, the first number is likely a header.
            // If even, they are all likely pairs.
            int startIdx = (tokens.size() % 2 != 0) ? 1 : 0;

            for (int i = startIdx; i < tokens.size() - 1; i += 2) {
                addEdge(tokens.get(i), tokens.get(i + 1));
            }
            System.out.println("Successfully loaded " + allVertices.size() + " vertices.");
        } catch (FileNotFoundException e) {
            System.err.println("Error: Could not find file at " + filename);
        }
    }

    // --- TASK 4: SINK ELIMINATION ALGORITHM ---
    /**
     * Removes sinks iteratively to check for acyclicity.
     */
    public static void checkAcyclicity() {
        Queue<Integer> sinks = new LinkedList<>();

        // 1. Identify initial sinks (out-degree = 0)
        for (Integer v : allVertices) {
            if (outDegrees.get(v) == 0) {
                sinks.add(v);
            }
        }

        System.out.println("--- Starting Sink Elimination ---");
        // 2. Process and remove sinks
        while (!sinks.isEmpty()) {
            int s = sinks.poll();
            System.out.println("Removing sink: " + s); // Task 4: Output steps

            // Find nodes that point to 's' and decrement their out-degree
            List<Integer> parents = reverseAdjList.getOrDefault(s, new ArrayList<>());
            for (int parent : parents) {
                if (allVertices.contains(parent)) {
                    outDegrees.put(parent, outDegrees.get(parent) - 1);
                    if (outDegrees.get(parent) == 0) {
                        sinks.add(parent);
                    }
                }
            }
            allVertices.remove(s);
        }

        // 3. Final Verdict
        if (allVertices.isEmpty()) {
            System.out.println("\nRESULT: YES (Graph is Acyclic)");
        } else {
            System.out.println("\nRESULT: NO (Graph is Cyclic)");
            findAndPrintCycle(); // Task 5
        }
    }

    // --- TASK 5: CYCLE DETECTION ---
    /**
     * Locates a cycle among the remaining nodes using DFS.
     */
    private static void findAndPrintCycle() {
        Set<Integer> visited = new HashSet<>();
        for (int node : allVertices) {
            if (!visited.contains(node)) {
                if (dfs(node, visited, new LinkedHashSet<>())) return;
            }
        }
    }

    private static boolean dfs(int curr, Set<Integer> visited, LinkedHashSet<Integer> path) {
        if (path.contains(curr)) {
            printFormattedCycle(path, curr);
            return true;
        }
        if (visited.contains(curr)) return false;

        visited.add(curr);
        path.add(curr);

        for (int neighbor : adj.getOrDefault(curr, new ArrayList<>())) {
            if (allVertices.contains(neighbor)) {
                if (dfs(neighbor, visited, path)) return true;
            }
        }
        path.remove(curr);
        return false;
    }

    private static void printFormattedCycle(LinkedHashSet<Integer> path, int startNode) {
        System.out.print("Cycle found: ");
        boolean foundStart = false;
        for (int node : path) {
            if (node == startNode) foundStart = true;
            if (foundStart) System.out.print(node + " -> ");
        }
        System.out.println(startNode);
    }

    public static void main(String[] args) {
        String filePath = "benchmarks/acyclic/a_40_1.txt"; // Update path for testing

        loadGraph(filePath);
        long startTime = System.currentTimeMillis();
        checkAcyclicity();
        long endTime = System.currentTimeMillis();

        System.out.println("Runtime: " + (endTime - startTime) + " ms"); // For Task 6
    }
}
