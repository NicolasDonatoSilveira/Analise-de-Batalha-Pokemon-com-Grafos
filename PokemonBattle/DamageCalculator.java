public class DamageCalculator {

    public static int calculate(Pokemon attacker, Pokemon defender, Move move) {

        if (move.category == Category.STATUS)
            return 0;

        double atkStat = (move.category == Category.PHYSICAL)
                ? attacker.attack
                : attacker.spAttack;

        double defStat = (move.category == Category.PHYSICAL)
                ? defender.defense
                : defender.spDefense;

        double effectiveness = 1.0;

        for (Type t : defender.types)
            effectiveness *= TypeChart.get(move.type, t);

        double stab = 1.0;
        for (Type t : attacker.types) {
            if (t == move.type) {
                stab = 1.5;
                break;
            }
        }

        double damage = (((22.0 * move.power * (atkStat / defStat)) / 50.0) + 2.0) * stab * effectiveness;

        double percent = (damage / defender.hp) * 100.0;

        int rounded = (int) Math.ceil(percent / 10.0) * 10;

        return Math.max(10, rounded);
    }
}