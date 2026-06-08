import java.util.*;

public class BattleGraph {

    public static class Node {
        public State state;
        public List<Edge> edges = new ArrayList<>();
        public boolean isTerminal;

        public Node(State state) {
            this.state = state;
            this.isTerminal = (state.hp1 <= 0 || state.hp2 <= 0);
        }
    }

    public static class Edge {
        public Move move1, move2;
        public Node target;

        public Edge(Move move1, Move move2, Node target) {
            this.move1 = move1;
            this.move2 = move2;
            this.target = target;
        }
    }
public String toDot() {
    StringBuilder sb = new StringBuilder();
    sb.append("digraph BattleGraph {\n");
    sb.append("  rankdir=TB;\n");
    sb.append("  node [shape=box, fontsize=10];\n\n");

    for (Node node : nodes.values()) {
        String key = node.state.identity();
        String label = node.state.p1.name + " " + node.state.hp1 + "%\\n"
                     + node.state.p2.name + " " + node.state.hp2 + "%";

        // Cor do nodo: verde = p1 venceu, vermelho = p2 venceu, azul = em jogo
        String color;
        if (node.isTerminal && node.state.hp1 > 0) color = "lightgreen";
        else if (node.isTerminal && node.state.hp2 > 0) color = "salmon";
        else color = "lightblue";

        sb.append("  \"").append(key).append("\"")
          .append(" [label=\"").append(label).append("\"")
          .append(", style=filled, fillcolor=").append(color).append("];\n");

        for (Edge e : node.edges) {
            String targetKey = e.target.state.identity();
            String edgeLabel = e.move1.name + "\\n" + e.move2.name;
            sb.append("  \"").append(key).append("\" -> \"")
              .append(targetKey).append("\"")
              .append(" [label=\"").append(edgeLabel).append("\"];\n");
        }
    }

    sb.append("}\n");
    return sb.toString();
}
    private Map<String, Node> nodes = new HashMap<>();
    private Node root;

    public BattleGraph(State initialState) {
        this.root = buildGraph(initialState);
    }

    private Node buildGraph(State state) {
        String key = state.identity();

        if (nodes.containsKey(key)) {
            return nodes.get(key);
        }

        Node node = new Node(state);
        nodes.put(key, node); // registra ANTES de expandir para evitar loop infinito

        if (!node.isTerminal) {
            for (int i = 0; i < state.p1.moves.size(); i++) {
                for (int j = 0; j < state.p2.moves.size(); j++) {
                    State next = state.step(i, j);
                    Node nextNode = buildGraph(next);
                    node.edges.add(new Edge(
                        state.p1.moves.get(i),
                        state.p2.moves.get(j),
                        nextNode
                    ));
                }
            }
        }

        return node;
    }

    public Set<String> findInfiniteLoops() {
        Set<String> visited = new HashSet<>();
        Set<String> inStack = new HashSet<>();
        Set<String> loopStates = new HashSet<>();

        for (Node node : nodes.values()) {
            dfs(node, visited, inStack, loopStates);
        }
        return loopStates;
    }

    private void dfs(Node node, Set<String> visited, Set<String> inStack, Set<String> loopStates) {
        String key = node.state.identity();
        if (inStack.contains(key)) {
            loopStates.add(key);
            return;
        }
        if (visited.contains(key)) return;

        visited.add(key);
        inStack.add(key);
        for (Edge e : node.edges) dfs(e.target, visited, inStack, loopStates);
        inStack.remove(key);
    }

    public int[] countWins() {
        int[] wins = new int[2]; // wins[0] = p1, wins[1] = p2
        for (Node node : nodes.values()) {
            if (node.isTerminal) {
                if (node.state.hp1 > 0) wins[0]++;
                else wins[1]++;
            }
        }
        return wins;
    }

    public boolean p1AlwaysWins() {
        return checkAlwaysWins(root, new HashSet<>(), true);
    }

    public boolean p2AlwaysWins() {
        return checkAlwaysWins(root, new HashSet<>(), false);
    }

    private boolean checkAlwaysWins(Node node, Set<String> visited, boolean checkP1) {
        String key = node.state.identity();
        if (visited.contains(key)) return true;
        if (node.isTerminal) {
            return checkP1 ? node.state.hp1 > 0 : node.state.hp2 > 0;
        }

        visited.add(key);
        for (Edge e : node.edges) {
            if (!checkAlwaysWins(e.target, new HashSet<>(visited), checkP1)) {
                return false;
            }
        }
        return true;
    }

    public Node getRoot() { return root; }
    public Map<String, Node> getAllNodes() { return nodes; }
}