import java.util.*;

public class Battle {

    private List<Pokemon> teamA;
    private List<Pokemon> teamB;

    // Cópias dos times originais para usar na análise de grafos
    private List<Pokemon> originalTeamA;
    private List<Pokemon> originalTeamB;

    private int activeA = 0;
    private int activeB = 0;

    public Battle(List<Pokemon> teamA, List<Pokemon> teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
        this.originalTeamA = new ArrayList<>(teamA);
        this.originalTeamB = new ArrayList<>(teamB);
    }

    public void startBattle() {

        while (teamA.size() > 0 && teamB.size() > 0) {

            Pokemon p1 = teamA.get(activeA);
            Pokemon p2 = teamB.get(activeB);

            System.out.println("\n====================");
            System.out.println(p1.name + " VS " + p2.name);

            State state = new State(p1, p2);

            state = battlePokemon(state);

            p1.currentHP = state.hp1;
            p2.currentHP = state.hp2;

            if (state.hp1 <= 0) {
                System.out.println(p1.name + " foi derrotado!");
                teamA.remove(activeA);
                if (!teamA.isEmpty()) activeA = NextPokemon.TeamPicker(teamB.get(activeB), teamA).peek().position;
            }

            if (state.hp2 <= 0) {
                System.out.println(p2.name + " foi derrotado!");
                teamB.remove(activeB);
                if (!teamB.isEmpty()) activeB = NextPokemon.TeamPicker(teamA.get(activeA), teamB).peek().position;
            }
        }

        if (activeA >= teamA.size())
            System.out.println("\nTIME B VENCEU!");
        else
            System.out.println("\nTIME A VENCEU!");
    }

 public void exportGraph(Pokemon p1, Pokemon p2, String filename) {
    try {
        p1.currentHP = 100;
        p2.currentHP = 100;
        State initial = new State(p1, p2);
        BattleGraph graph = new BattleGraph(initial);

        java.nio.file.Files.writeString(
            java.nio.file.Path.of(filename),
            graph.toDot()
        );
        System.out.println("Grafo exportado: " + filename);
    } catch (Exception e) {
        System.out.println("Erro ao exportar grafo: " + e.getMessage());
    }
}
    public void analyzeGraphs() {

        System.out.println("\n============================================================");
        System.out.println("ANÁLISE DE GRAFOS — todos os matchups 1v1");
        System.out.println("============================================================");

        int totalWinsA = 0;
        int totalWinsB = 0;
        Map<String, Integer> pokemonWins = new LinkedHashMap<>();
        List<String> alwaysWinMatches = new ArrayList<>();
        List<String> infiniteMatches = new ArrayList<>();
        List<String> typeDisadvantageWins = new ArrayList<>();

        for (Pokemon p1 : originalTeamA) {
            for (Pokemon p2 : originalTeamB) {

                p1.currentHP = 100;
                p2.currentHP = 100;

                State initial = new State(p1, p2);
                BattleGraph graph = new BattleGraph(initial);

                int[] wins = graph.countWins();
                int winsP1 = wins[0];
                int winsP2 = wins[1];

                totalWinsA += winsP1;
                totalWinsB += winsP2;

                if (winsP1 > 0) pokemonWins.merge(p1.name, winsP1, Integer::sum);
                if (winsP2 > 0) pokemonWins.merge(p2.name, winsP2, Integer::sum);

                if (graph.p1AlwaysWins())
                    alwaysWinMatches.add(p1.name + " sempre vence " + p2.name);
                else if (graph.p2AlwaysWins())
                    alwaysWinMatches.add(p2.name + " sempre vence " + p1.name);

                Set<String> loops = graph.findInfiniteLoops();
                if (!loops.isEmpty())
                    infiniteMatches.add(p1.name + " vs " + p2.name + " (" + loops.size() + " estado(s) em ciclo)");

                double typeAdv = typeAdvantage(p1, p2);
                if (typeAdv < 1.0 && winsP1 > 0)
                    typeDisadvantageWins.add(p1.name + " (desvantagem x" + typeAdv + ") venceu " + p2.name + " em " + winsP1 + " cenário(s)");
                else if (typeAdv > 1.0 && winsP2 > 0)
                    typeDisadvantageWins.add(p2.name + " (desvantagem x" + (1.0 / typeAdv) + ") venceu " + p1.name + " em " + winsP2 + " cenário(s)");

                System.out.printf("%-12s vs %-12s | nodos: %3d | vitórias A: %2d | vitórias B: %2d%n",
                    p1.name, p2.name, graph.getAllNodes().size(), winsP1, winsP2);
            }
        }

        System.out.println("\n============================================================");
        System.out.println("1) Qual time tem maior chance de vitória num embate real?");
        System.out.println("============================================================");
        System.out.println("   Time A — vitórias totais: " + totalWinsA);
        System.out.println("   Time B — vitórias totais: " + totalWinsB);
        System.out.println("   Vantagem: " + (totalWinsA > totalWinsB ? "TIME A" : totalWinsB > totalWinsA ? "TIME B" : "EMPATE"));

        System.out.println("\n============================================================");
        System.out.println("2) Qual Pokémon possui o melhor desempenho geral?");
        System.out.println("============================================================");
        pokemonWins.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .forEach(e -> System.out.printf("   %-12s — %d vitória(s)%n", e.getKey(), e.getValue()));

        System.out.println("\n============================================================");
        System.out.println("3) Existe batalha em que um Pokémon sempre vença?");
        System.out.println("============================================================");
        if (alwaysWinMatches.isEmpty())
            System.out.println("   Nenhuma batalha com vencedor garantido encontrada.");
        else
            alwaysWinMatches.forEach(s -> System.out.println("   " + s));

        System.out.println("\n============================================================");
        System.out.println("4) Existem estados em que a batalha se torna interminável?");
        System.out.println("============================================================");
        if (infiniteMatches.isEmpty())
            System.out.println("   Nenhum ciclo detectado.");
        else
            infiniteMatches.forEach(s -> System.out.println("   " + s));

        System.out.println("\n============================================================");
        System.out.println("5) Pokémon em desvantagem de tipo ainda consegue vencer?");
        System.out.println("============================================================");
        if (typeDisadvantageWins.isEmpty())
            System.out.println("   Nenhum caso encontrado.");
        else
            typeDisadvantageWins.forEach(s -> System.out.println("   " + s));
    }

    private double typeAdvantage(Pokemon p1, Pokemon p2) {
        double atkAdv = 1.0;
        for (Type t1 : p1.types)
            for (Type t2 : p2.types)
                atkAdv *= TypeChart.get(t1, t2);
        return atkAdv;
    }

    private State battlePokemon(State state) {

        while (state.hp1 > 0 && state.hp2 > 0) {

            int move1 = state.p1.moves.indexOf(NextPokemon.MovePicker(state.p2, state.p1).move);
            String move1name = state.p1.moves.get(move1).name;

            int move2 = state.p2.moves.indexOf(NextPokemon.MovePicker(state.p1, state.p2).move);
            String move2name = state.p2.moves.get(move2).name;

            state = state.step(move1, move2);

            if (state.p1.speed >= state.p2.speed) {
                System.out.println(
                    "[" + state.p1.name + "] Usou: " + move1name + " - HP: " + state.hp1 + "%" + " Score: " + NextPokemon.MovePicker(state.p2, state.p1).moveScore
                );
                if (state.hp2 == 0) {
                    System.out.println(
                        "[" + state.p2.name + "] Tentou usar: " + move2name + " - HP: " + state.hp2 + "%" + " Score: " + NextPokemon.MovePicker(state.p1, state.p2).moveScore
                    );
                } else {
                    System.out.println(
                        "[" + state.p2.name + "] Usou: " + move2name + " - HP: " + state.hp2 + "%" + " Score: " + NextPokemon.MovePicker(state.p1, state.p2).moveScore
                    );
                }
            } else {
                System.out.println(
                    "[" + state.p2.name + "] Usou: " + move2name + " - HP: " + state.hp2 + "%" + " Score: " + NextPokemon.MovePicker(state.p1, state.p2).moveScore
                );
                if (state.hp1 == 0) {
                    System.out.println(
                        "[" + state.p1.name + "] Tentou usar: " + move1name + " - HP: " + state.hp1 + "%" + " Score: " + NextPokemon.MovePicker(state.p2, state.p1).moveScore
                    );
                } else {
                    System.out.println(
                        "[" + state.p1.name + "] Usou: " + move1name + " - HP: " + state.hp1 + "%" + " Score: " + NextPokemon.MovePicker(state.p2, state.p1).moveScore
                    );
                }
            }

            System.out.println("----------------");
        }

        return state;
    }
}