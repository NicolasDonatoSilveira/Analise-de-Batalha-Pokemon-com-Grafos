import java.util.Arrays;

public class Pokedex {

    public static final Pokemon charizard = new Pokemon(
        "Charizard", 
        Arrays.asList(Type.FIRE, Type.FLYING), 
        78,  
        84,  
        78, 
        109,  
        85, 
        100, 
        Arrays.asList(MoveDb.Flamethrower, MoveDb.Hurricane,   MoveDb.ShadowBall,  MoveDb.Recover));

    public static final Pokemon feraligatr = new Pokemon(
        "Feraligatr",
        Arrays.asList(Type.WATER),                 
        85, 
        105, 
        100,  
        79,  
        83,  
        78, 
        Arrays.asList(MoveDb.Liquidation, MoveDb.IcePunch, MoveDb.Crunch, MoveDb.Earthquake));

    public static final Pokemon scizor = new Pokemon(
        "Scizor",
        Arrays.asList(Type.BUG, Type.STEEL),
        70,
        130,
        100,
        55,
        80,
        65,
        Arrays.asList(MoveDb.IronHead, MoveDb.MetalClaw, MoveDb.BugBuzz, MoveDb.Recover));

    public static final Pokemon caterpie = new Pokemon(
        "Catatau",
        Arrays.asList(Type.BUG),
        700,
        1310,
        1100,
        505,
        801,
        650,
        Arrays.asList(MoveDb.SolarBeam, MoveDb.LotusPrimaria, MoveDb.BugBuzz, MoveDb.Recover));
    public static final Pokemon decidueye = new Pokemon(
        "Decidueye",
        Arrays.asList(Type.GRASS, Type.GHOST),
        78,
        107,
        75,
        100,
        100,
        70,
        Arrays.asList(MoveDb.LeafBlade, MoveDb.ShadowClaw, MoveDb.EnergyBall, MoveDb.Recover));
    
    public static final Pokemon garchomp = new Pokemon(
        "Garchomp",
        Arrays.asList(Type.DRAGON, Type.GROUND),
        108,
        130,
        95,
        80,
        85,
        102,
        Arrays.asList(MoveDb.Earthquake, MoveDb.DragonClaw, MoveDb.Crunch, MoveDb.FirePunch));
    
    public static final Pokemon reuniclus = new Pokemon(
        "Reuniclus",
        Arrays.asList(Type.PSYCHIC),
        110,
        65,
        75,
        125,
        85,
        30,
        Arrays.asList(MoveDb.PsychicMove, MoveDb.Psystrike, MoveDb.ShadowBall, MoveDb.Recover));

    public static final Pokemon blastoise = new Pokemon(
        "Blastoise",
        Arrays.asList(Type.WATER),
        79,  
        83, 
        100,  
        85, 
        105,  
        78,
        Arrays.asList(MoveDb.HydroPump, MoveDb.IceBeam, MoveDb.AuraSphere, MoveDb.Recover));

    public static final Pokemon blaziken = new Pokemon(
        "Blaziken",
        Arrays.asList(Type.FIRE, Type.FIGHTING),
        80, 
        120,  
        70,
        110,
        70,
        80,
        Arrays.asList(MoveDb.Flamethrower, MoveDb.CloseCombat, MoveDb.FirePunch, MoveDb.ThunderPunch));

    public static final Pokemon chesnaught = new Pokemon(
        "Chesnaught",
        Arrays.asList(Type.GRASS, Type.FIGHTING),
        88, 
        107, 
        122,  
        74,  
        75,  
        64,
        Arrays.asList(MoveDb.LeafBlade, MoveDb.CloseCombat, MoveDb.Earthquake, MoveDb.Recover));

    public static final Pokemon tyranitar = new Pokemon(
        "Tyranitar",
        Arrays.asList(Type.ROCK, Type.DARK),
        100, 
        134, 
        110,  
        95, 
        100,  
        61,
        Arrays.asList(MoveDb.Crunch, MoveDb.RockSlide, MoveDb.Earthquake, MoveDb.IcePunch));

    public static final Pokemon gengar = new Pokemon(
        "Gengar",
        Arrays.asList(Type.GHOST, Type.POISON),
        60,  
        65,  
        60, 
        130,  
        75, 
        110,
        Arrays.asList(MoveDb.ShadowBall, MoveDb.SludgeBomb, MoveDb.Thunderbolt, MoveDb.Recover));

    public static final Pokemon alakazam = new Pokemon(
        "Alakazam",
        Arrays.asList(Type.PSYCHIC),
        55,  
        50,  
        45, 
        135,  
        95, 
        120,
        Arrays.asList(MoveDb.PsychicMove, MoveDb.Psystrike, MoveDb.ShadowBall, MoveDb.Recover));
}
