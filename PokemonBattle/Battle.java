import java.util.*;

public class Battle {

    private List<Pokemon> teamA;
    private List<Pokemon> teamB;

    private int activeA = 0;
    private int activeB = 0;

    public Battle(List<Pokemon> teamA, List<Pokemon> teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
    }

    public void startBattle() {

        while (activeA < teamA.size() && activeB < teamB.size()) {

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
                activeA++;
            }

            if (state.hp2 <= 0) {
                System.out.println(p2.name + " foi derrotado!");
                activeB++;
            }
        }

        if (activeA >= teamA.size())
            System.out.println("\nTIME B VENCEU!");
        else
            System.out.println("\nTIME A VENCEU!");
    }

    private State battlePokemon(State state) {

        Random rand = new Random();

        while (state.hp1 > 0 && state.hp2 > 0) {

            int move1 =
                rand.nextInt(state.p1.moves.size());

            int move2 =
                rand.nextInt(state.p2.moves.size());

            state = state.step(move1, move2);

            System.out.println(
                state.p1.name + " HP: " + state.hp1
            );

            System.out.println(
                state.p2.name + " HP: " + state.hp2
            );

            System.out.println("----------------");
        }

        return state;
    }
    
}