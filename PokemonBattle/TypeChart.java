import java.util.*;

public class TypeChart {

    private static final double[][] chart =
            new double[Type.values().length][Type.values().length];

    static {
        for (int i = 0; i < chart.length; i++)
            Arrays.fill(chart[i], 1.0);

        // =========================
        // NORMAL
        // =========================
        chart[Type.NORMAL.ordinal()][Type.ROCK.ordinal()] = 0.5;
        chart[Type.NORMAL.ordinal()][Type.STEEL.ordinal()] = 0.5;
        chart[Type.NORMAL.ordinal()][Type.GHOST.ordinal()] = 0;

        // =========================
        // FIRE
        // =========================
        chart[Type.FIRE.ordinal()][Type.GRASS.ordinal()] = 2;
        chart[Type.FIRE.ordinal()][Type.ICE.ordinal()] = 2;
        chart[Type.FIRE.ordinal()][Type.BUG.ordinal()] = 2;
        chart[Type.FIRE.ordinal()][Type.STEEL.ordinal()] = 2;

        chart[Type.FIRE.ordinal()][Type.FIRE.ordinal()] = 0.5;
        chart[Type.FIRE.ordinal()][Type.WATER.ordinal()] = 0.5;
        chart[Type.FIRE.ordinal()][Type.ROCK.ordinal()] = 0.5;
        chart[Type.FIRE.ordinal()][Type.DRAGON.ordinal()] = 0.5;

        // =========================
        // WATER
        // =========================
        chart[Type.WATER.ordinal()][Type.FIRE.ordinal()] = 2;
        chart[Type.WATER.ordinal()][Type.GROUND.ordinal()] = 2;
        chart[Type.WATER.ordinal()][Type.ROCK.ordinal()] = 2;

        chart[Type.WATER.ordinal()][Type.WATER.ordinal()] = 0.5;
        chart[Type.WATER.ordinal()][Type.GRASS.ordinal()] = 0.5;
        chart[Type.WATER.ordinal()][Type.DRAGON.ordinal()] = 0.5;

        // =========================
        // ELECTRIC
        // =========================
        chart[Type.ELECTRIC.ordinal()][Type.WATER.ordinal()] = 2;
        chart[Type.ELECTRIC.ordinal()][Type.FLYING.ordinal()] = 2;

        chart[Type.ELECTRIC.ordinal()][Type.ELECTRIC.ordinal()] = 0.5;
        chart[Type.ELECTRIC.ordinal()][Type.GRASS.ordinal()] = 0.5;
        chart[Type.ELECTRIC.ordinal()][Type.DRAGON.ordinal()] = 0.5;

        chart[Type.ELECTRIC.ordinal()][Type.GROUND.ordinal()] = 0;

        // =========================
        // GRASS
        // =========================
        chart[Type.GRASS.ordinal()][Type.WATER.ordinal()] = 2;
        chart[Type.GRASS.ordinal()][Type.GROUND.ordinal()] = 2;
        chart[Type.GRASS.ordinal()][Type.ROCK.ordinal()] = 2;

        chart[Type.GRASS.ordinal()][Type.FIRE.ordinal()] = 0.5;
        chart[Type.GRASS.ordinal()][Type.GRASS.ordinal()] = 0.5;
        chart[Type.GRASS.ordinal()][Type.POISON.ordinal()] = 0.5;
        chart[Type.GRASS.ordinal()][Type.FLYING.ordinal()] = 0.5;
        chart[Type.GRASS.ordinal()][Type.BUG.ordinal()] = 0.5;
        chart[Type.GRASS.ordinal()][Type.DRAGON.ordinal()] = 0.5;
        chart[Type.GRASS.ordinal()][Type.STEEL.ordinal()] = 0.5;

        // =========================
        // ICE
        // =========================
        chart[Type.ICE.ordinal()][Type.GRASS.ordinal()] = 2;
        chart[Type.ICE.ordinal()][Type.GROUND.ordinal()] = 2;
        chart[Type.ICE.ordinal()][Type.FLYING.ordinal()] = 2;
        chart[Type.ICE.ordinal()][Type.DRAGON.ordinal()] = 2;

        chart[Type.ICE.ordinal()][Type.FIRE.ordinal()] = 0.5;
        chart[Type.ICE.ordinal()][Type.WATER.ordinal()] = 0.5;
        chart[Type.ICE.ordinal()][Type.ICE.ordinal()] = 0.5;
        chart[Type.ICE.ordinal()][Type.STEEL.ordinal()] = 0.5;

        // =========================
        // FIGHTING
        // =========================
        chart[Type.FIGHTING.ordinal()][Type.NORMAL.ordinal()] = 2;
        chart[Type.FIGHTING.ordinal()][Type.ICE.ordinal()] = 2;
        chart[Type.FIGHTING.ordinal()][Type.ROCK.ordinal()] = 2;
        chart[Type.FIGHTING.ordinal()][Type.DARK.ordinal()] = 2;
        chart[Type.FIGHTING.ordinal()][Type.STEEL.ordinal()] = 2;

        chart[Type.FIGHTING.ordinal()][Type.POISON.ordinal()] = 0.5;
        chart[Type.FIGHTING.ordinal()][Type.FLYING.ordinal()] = 0.5;
        chart[Type.FIGHTING.ordinal()][Type.PSYCHIC.ordinal()] = 0.5;
        chart[Type.FIGHTING.ordinal()][Type.BUG.ordinal()] = 0.5;
        chart[Type.FIGHTING.ordinal()][Type.FAIRY.ordinal()] = 0.5;

        chart[Type.FIGHTING.ordinal()][Type.GHOST.ordinal()] = 0;

        // =========================
        // POISON
        // =========================
        chart[Type.POISON.ordinal()][Type.GRASS.ordinal()] = 2;
        chart[Type.POISON.ordinal()][Type.FAIRY.ordinal()] = 2;

        chart[Type.POISON.ordinal()][Type.POISON.ordinal()] = 0.5;
        chart[Type.POISON.ordinal()][Type.GROUND.ordinal()] = 0.5;
        chart[Type.POISON.ordinal()][Type.ROCK.ordinal()] = 0.5;
        chart[Type.POISON.ordinal()][Type.GHOST.ordinal()] = 0.5;

        chart[Type.POISON.ordinal()][Type.STEEL.ordinal()] = 0;

        // =========================
        // GROUND
        // =========================
        chart[Type.GROUND.ordinal()][Type.FIRE.ordinal()] = 2;
        chart[Type.GROUND.ordinal()][Type.ELECTRIC.ordinal()] = 2;
        chart[Type.GROUND.ordinal()][Type.POISON.ordinal()] = 2;
        chart[Type.GROUND.ordinal()][Type.ROCK.ordinal()] = 2;
        chart[Type.GROUND.ordinal()][Type.STEEL.ordinal()] = 2;

        chart[Type.GROUND.ordinal()][Type.GRASS.ordinal()] = 0.5;
        chart[Type.GROUND.ordinal()][Type.BUG.ordinal()] = 0.5;

        chart[Type.GROUND.ordinal()][Type.FLYING.ordinal()] = 0;

        // =========================
        // FLYING
        // =========================
        chart[Type.FLYING.ordinal()][Type.GRASS.ordinal()] = 2;
        chart[Type.FLYING.ordinal()][Type.FIGHTING.ordinal()] = 2;
        chart[Type.FLYING.ordinal()][Type.BUG.ordinal()] = 2;

        chart[Type.FLYING.ordinal()][Type.ELECTRIC.ordinal()] = 0.5;
        chart[Type.FLYING.ordinal()][Type.ROCK.ordinal()] = 0.5;
        chart[Type.FLYING.ordinal()][Type.STEEL.ordinal()] = 0.5;

        // =========================
        // PSYCHIC
        // =========================
        chart[Type.PSYCHIC.ordinal()][Type.FIGHTING.ordinal()] = 2;
        chart[Type.PSYCHIC.ordinal()][Type.POISON.ordinal()] = 2;

        chart[Type.PSYCHIC.ordinal()][Type.PSYCHIC.ordinal()] = 0.5;
        chart[Type.PSYCHIC.ordinal()][Type.STEEL.ordinal()] = 0.5;

        chart[Type.PSYCHIC.ordinal()][Type.DARK.ordinal()] = 0;

        // =========================
        // BUG
        // =========================
        chart[Type.BUG.ordinal()][Type.GRASS.ordinal()] = 2;
        chart[Type.BUG.ordinal()][Type.PSYCHIC.ordinal()] = 2;
        chart[Type.BUG.ordinal()][Type.DARK.ordinal()] = 2;

        chart[Type.BUG.ordinal()][Type.FIRE.ordinal()] = 0.5;
        chart[Type.BUG.ordinal()][Type.FIGHTING.ordinal()] = 0.5;
        chart[Type.BUG.ordinal()][Type.POISON.ordinal()] = 0.5;
        chart[Type.BUG.ordinal()][Type.FLYING.ordinal()] = 0.5;
        chart[Type.BUG.ordinal()][Type.GHOST.ordinal()] = 0.5;
        chart[Type.BUG.ordinal()][Type.STEEL.ordinal()] = 0.5;
        chart[Type.BUG.ordinal()][Type.FAIRY.ordinal()] = 0.5;

        // =========================
        // ROCK
        // =========================
        chart[Type.ROCK.ordinal()][Type.FIRE.ordinal()] = 2;
        chart[Type.ROCK.ordinal()][Type.ICE.ordinal()] = 2;
        chart[Type.ROCK.ordinal()][Type.FLYING.ordinal()] = 2;
        chart[Type.ROCK.ordinal()][Type.BUG.ordinal()] = 2;

        chart[Type.ROCK.ordinal()][Type.FIGHTING.ordinal()] = 0.5;
        chart[Type.ROCK.ordinal()][Type.GROUND.ordinal()] = 0.5;
        chart[Type.ROCK.ordinal()][Type.STEEL.ordinal()] = 0.5;

        // =========================
        // GHOST
        // =========================
        chart[Type.GHOST.ordinal()][Type.PSYCHIC.ordinal()] = 2;
        chart[Type.GHOST.ordinal()][Type.GHOST.ordinal()] = 2;

        chart[Type.GHOST.ordinal()][Type.DARK.ordinal()] = 0.5;

        chart[Type.GHOST.ordinal()][Type.NORMAL.ordinal()] = 0;
        chart[Type.GHOST.ordinal()][Type.FIGHTING.ordinal()] = 0;

        // =========================
        // DRAGON
        // =========================
        chart[Type.DRAGON.ordinal()][Type.DRAGON.ordinal()] = 2;

        chart[Type.DRAGON.ordinal()][Type.STEEL.ordinal()] = 0.5;
        chart[Type.DRAGON.ordinal()][Type.FAIRY.ordinal()] = 0;

        // =========================
        // DARK
        // =========================
        chart[Type.DARK.ordinal()][Type.PSYCHIC.ordinal()] = 2;
        chart[Type.DARK.ordinal()][Type.GHOST.ordinal()] = 2;

        chart[Type.DARK.ordinal()][Type.FIGHTING.ordinal()] = 0.5;
        chart[Type.DARK.ordinal()][Type.DARK.ordinal()] = 0.5;
        chart[Type.DARK.ordinal()][Type.FAIRY.ordinal()] = 0.5;

        // =========================
        // STEEL
        // =========================
        chart[Type.STEEL.ordinal()][Type.ICE.ordinal()] = 2;
        chart[Type.STEEL.ordinal()][Type.ROCK.ordinal()] = 2;
        chart[Type.STEEL.ordinal()][Type.FAIRY.ordinal()] = 2;

        chart[Type.STEEL.ordinal()][Type.FIRE.ordinal()] = 0.5;
        chart[Type.STEEL.ordinal()][Type.WATER.ordinal()] = 0.5;
        chart[Type.STEEL.ordinal()][Type.ELECTRIC.ordinal()] = 0.5;
        chart[Type.STEEL.ordinal()][Type.STEEL.ordinal()] = 0.5;

        // =========================
        // FAIRY
        // =========================
        chart[Type.FAIRY.ordinal()][Type.FIGHTING.ordinal()] = 2;
        chart[Type.FAIRY.ordinal()][Type.DRAGON.ordinal()] = 2;
        chart[Type.FAIRY.ordinal()][Type.DARK.ordinal()] = 2;

        chart[Type.FAIRY.ordinal()][Type.FIRE.ordinal()] = 0.5;
        chart[Type.FAIRY.ordinal()][Type.POISON.ordinal()] = 0.5;
        chart[Type.FAIRY.ordinal()][Type.STEEL.ordinal()] = 0.5;
        }

    public static double get(Type atk, Type def) {
        return chart[atk.ordinal()][def.ordinal()];
    }
}