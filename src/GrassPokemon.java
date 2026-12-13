import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon{
    private static final String type = "grass";

    private static final List<String> attacks = Arrays.asList("LeafStorm", "SolarBeam", "LeechSeed", "LeafBlade");

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, type);
    }

    public void leafStorm(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Leaf Storm on " + opponent.getName());
        calculateGrassDamage(opponent, 60, 40, 20);
    }

    public void solarBeam(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Solar Beam on " + opponent.getName());
        calculateGrassDamage(opponent, 120, 80, 40);
    }

    public void leechSeed(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Leech Seed on " + opponent.getName());
        switch (opponent.getType()) {
            case "water" -> {
                System.out.println(opponent.getName() + " loses 20 hp");
                System.out.println(challenger.getName() + " gains 20 hp");
                opponent.setHp(opponent.getHp() - 20);
                challenger.setHp(challenger.getHp() + 20);
            }
            case "fire" -> {
                System.out.println(opponent.getName() + " loses 5 hp");
                System.out.println(challenger.getName() + " gains 5 hp");
                opponent.setHp(opponent.getHp() - 5);
                challenger.setHp(challenger.getHp() + 5);
            }
            default -> {
                System.out.println(opponent.getName() + " loses 10 hp");
                System.out.println(challenger.getName() + " gains 10 hp");
                opponent.setHp(opponent.getHp() - 10);
                challenger.setHp(challenger.getHp() + 10);
            }
        }
    }

    public void leafBlade(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Solar Beam on " + opponent.getName());
        calculateGrassDamage(opponent, 80, 60, 30);
    }

    public List<String> getAttacks() {
        return attacks;
    }

}
