public class State {
    public Pokemon p1, p2;
    public int hp1, hp2;

    public State(Pokemon p1, Pokemon p2) {
        this.p1 = p1;
        this.p2 = p2;
        this.hp1 = p1.currentHP;
        this.hp2 = p2.currentHP;
    }

    public State(Pokemon p1, Pokemon p2, int hp1, int hp2) {
        this.p1 = p1;
        this.p2 = p2;
        this.hp1 = hp1;
        this.hp2 = hp2;
    }

    public String identity() {
        return p1.name + "_" + hp1 + "_" + p2.name + "_" + hp2;
    }

    public State step(int move1, int move2) {

        State next = new State(p1, p2, hp1, hp2);

        Move m1 = p1.moves.get(move1);
        Move m2 = p2.moves.get(move2);

        boolean p1First = p1.speed >= p2.speed;

        if (p1First) {
            if(next.hp1 > 0) apply(m1, p1, p2, next, true);
            if(next.hp2 > 0) apply(m2, p2, p1, next, false);
        } else {
            if(next.hp2 > 0) apply(m2, p2, p1, next, false);
            if(next.hp1 > 0) apply(m1, p1, p2, next, true);
        }

        return next;
    }

    private void apply(Move move, Pokemon attacker, Pokemon defender, State state, boolean isP1) {

        if (move.category == Category.STATUS && move.name.equals("Recover")) {
            if (isP1)
                state.hp1 = Math.min(100, state.hp1 + 50);
            else
                state.hp2 = Math.min(100, state.hp2 + 50);
            return;
        }

        int damage = DamageCalculator.calculate(attacker, defender, move);

        if (isP1)
            state.hp2 = Math.max(0, state.hp2 - damage);
        else
            state.hp1 = Math.max(0, state.hp1 - damage);
    }
}