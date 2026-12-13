import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon{
    private static final String type = "electric";
    private static final List<String> attacks = Arrays.asList("ThunderPunch", "ElectroBall", "Thunder", "VoltTackle");

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, type);
    }

    public void thunderPunch(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Thunder Punch on " + opponent.getName());
        calculateElectricDamage(opponent, 40, 20);

    }

    public void electroBall(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Electro Ball on " + opponent.getName());
        calculateElectricDamage(opponent, 60, 30);
    }

    public void thunder(Pokemon challenger, Pokemon opponent) { // When it is not raining thunder has a high chance of missing //
        System.out.println(challenger.getName() + " uses Thunder on " + opponent.getName());
        if (Math.random() < 0.70) {
            System.out.println("Thunder missed");
            return;
        }
        calculateElectricDamage(opponent, 120, 60);

    }

    public void voltTackle(Pokemon challenger, Pokemon opponent) {
        System.out.println(challenger.getName() + " uses Volt Tackle on " + opponent.getName());
        calculateElectricDamage(opponent, 80, 40);
        System.out.println(challenger.getName() + " hurts itself in the process!");
        System.out.println(challenger.getName() + " loses 20 hp.");
        challenger.setHp(challenger.getHp() - 20);
        System.out.println(challenger.getName() + " has " + challenger.getHp() + " hp left");
    }

    public List <String> getAttacks() {
        return attacks;
    }
}
