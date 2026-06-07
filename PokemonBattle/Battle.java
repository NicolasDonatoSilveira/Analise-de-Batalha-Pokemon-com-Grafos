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

    private State battlePokemon(State state) {

        while (state.hp1 > 0 && state.hp2 > 0) {

            int move1 = state.p1.moves.indexOf(NextPokemon.MovePicker(state.p2, state.p1).move);
            String move1name = state.p1.moves.get(move1).name;

            int move2 = state.p2.moves.indexOf(NextPokemon.MovePicker(state.p1, state.p2).move);
            String move2name = state.p2.moves.get(move2).name;

            state = state.step(move1, move2);

            if(state.p1.speed >= state.p2.speed){
                System.out.println(
                    "[" + state.p1.name + "] Usou: " + move1name + " - HP: " + state.hp1 + "%" + " Score: " + NextPokemon.MovePicker(state.p2, state.p1).moveScore
                );

                if (state.hp2 == 0){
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

                if (state.hp1 == 0){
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
