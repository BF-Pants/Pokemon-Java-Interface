import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon{
    private static final String type = "fire";

    private static final List<String> attacks = Arrays.asList("Inferno", "PyroBall", "FireLash", "FlameThrower");

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, type);
    }

    public void inferno(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Inferno on " + opponent.getName());
        calculateFireDamage(opponent, 80, 60, 30);
    }

    public void pyroBall(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses PyroBall on " + opponent.getName());
        calculateFireDamage(opponent, 90, 50, 40);
    }

    public void fireLash(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Fire Lash on " + opponent.getName());
        calculateFireDamage(opponent, 40, 30, 15);
    }

    public void flameThrower(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Flamethrower on " + opponent.getName());
        calculateFireDamage(opponent, 120, 80, 60);
    }

    public List<String> getAttacks() {
        return attacks;
    }

}
