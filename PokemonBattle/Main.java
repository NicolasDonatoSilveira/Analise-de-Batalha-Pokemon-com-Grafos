import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        List<Pokemon> teamA = new ArrayList<>();
        List<Pokemon> teamB = new ArrayList<>();

        teamA.add(Pokedex.caterpie);
        teamA.add(Pokedex.feraligatr);
        teamA.add(Pokedex.scizor);
        teamA.add(Pokedex.decidueye);
        teamA.add(Pokedex.garchomp);
        teamA.add(Pokedex.reuniclus);

        teamB.add(Pokedex.blastoise);
        teamB.add(Pokedex.blaziken);
        teamB.add(Pokedex.chesnaught);
        teamB.add(Pokedex.tyranitar);
        teamB.add(Pokedex.gengar);
        teamB.add(Pokedex.alakazam);

        Battle battle = new Battle(teamA, teamB);

        battle.startBattle();
        battle.analyzeGraphs();
        battle.exportGraph(Pokedex.garchomp, Pokedex.gengar, "garchomp_vs_gengar.dot");
    }
}
