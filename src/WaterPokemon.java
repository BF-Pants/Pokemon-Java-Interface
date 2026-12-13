import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon {

    private static final String type = "water";

    private static final List<String> attacks = Arrays.asList("Surf", "HydroPump", "HydroCanon", "RainDance");

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, type);
    }

    public void surf(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Surf on " + opponent.getName());
        calculateWaterDamage(opponent, 80, 60,30);
    }

    public void hydroPump(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Hydro Pump on " + opponent.getName());
        calculateWaterDamage(opponent, 120, 70, 40);
    }

    public void hydroCanon(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Surf on " + opponent.getName());
        calculateWaterDamage(opponent, 140, 80, 40);
    }

    public void rainDance(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Rain Dance");
        switch (opponent.getType()) {
            case "grass" -> {
                System.out.println(opponent.getName() + " gains 20 hp");
                opponent.setHp(opponent.getHp() + 20);
            }
            case "fire" -> {
                System.out.println(opponent.getName() + " loses 10 hp");
                opponent.setHp(opponent.getHp() - 10);
            }
            case "electric" -> System.out.println("has no effect on " + opponent.getName());
            case "water" -> {
                System.out.println(opponent.getName() + " gains 10 hp");
                opponent.setHp(opponent.getHp() + 10);
            }
        }

        System.out.println(opponent.getName() + " has " + opponent.getHp() + " hp left");
    }

    public List <String> getAttacks() {
        return attacks;
    }

}