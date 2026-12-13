public abstract class Pokemon {
    private final String name;
    private final int level;
    private int hp;
    private final String food;
    private final String sound;
    private final String type;

    public Pokemon(String name, int level, int hp, String food, String sound, String type) {
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.food = food;
        this.sound = sound;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }


    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String getFood() {
        return food;
    }

    public String getSound() {
        return sound;
    }

    public String getType() {
        return type;
    }



    public void calculateElectricDamage( Pokemon opponent , int superEffectiveDamage, int neutralDamage) {
        switch (opponent.getType()) {
            case "water" -> {
                System.out.println("It's super effective!");
                System.out.println(opponent.getName() + " loses " + superEffectiveDamage + " hp");
                opponent.setHp(opponent.getHp() - superEffectiveDamage);
            }
            case "fire", "electric", "grass" -> {
                System.out.println(opponent.getName() + " loses " + neutralDamage + " hp");
                opponent.setHp(opponent.getHp() - neutralDamage);
            }
        }
        System.out.println(opponent.getName() + " has " + opponent.getHp() + " hp left");
    }

    public void calculateFireDamage(Pokemon opponent, int superEffectiveDamage, int neutralDamage, int reducedDamage) {
        switch (opponent.getType()) {
            case "grass" -> {
                System.out.println("It's super effective!");
                System.out.println(opponent.getName() + " loses " + superEffectiveDamage + " hp");
                opponent.setHp(opponent.getHp() - superEffectiveDamage);
            }
            case "fire", "electric" -> {
                System.out.println(opponent.getName() + " loses " + neutralDamage + " hp");
                opponent.setHp(opponent.getHp() - neutralDamage);
            }
            case "water" -> {
                System.out.println(opponent.getName() + " loses" + reducedDamage + " hp");
                opponent.setHp(opponent.getHp() - reducedDamage);
            }
        }
        System.out.println(opponent.getName() + " has " + opponent.getHp() + " hp left");
    }

    public void calculateWaterDamage(Pokemon opponent, int superEffectiveDamage, int neutralDamage, int reducedDamage) {
        switch (opponent.getType()) {
            case "fire" -> {
                System.out.println("It's super effective!");
                System.out.println(opponent.getName() + " loses " + superEffectiveDamage + " hp");
                opponent.setHp(opponent.getHp() - superEffectiveDamage);
            }
            case "water" -> {
                System.out.println(opponent.getName() + " loses " + neutralDamage + " hp");
                opponent.setHp(opponent.getHp() - neutralDamage);
            }
            case "grass", "electric" -> {
                System.out.println(opponent.getName() + " loses" + reducedDamage + " hp");
                opponent.setHp(opponent.getHp() - reducedDamage);
            }
        }
        System.out.println(opponent.getName() + " has " + opponent.getHp() + " hp left");
    }

    public void calculateGrassDamage(Pokemon opponent, int superEffectiveDamage, int neutralDamage, int reducedDamage) {
        switch (opponent.getType()) {
            case "water" -> {
                System.out.println("It's super effective!");
                System.out.println(opponent.getName() + " loses " + superEffectiveDamage + " hp");
                opponent.setHp(opponent.getHp() - superEffectiveDamage);
            }
            case "grass", "electric" -> {
                System.out.println(opponent.getName() + " loses " + neutralDamage + " hp");
                opponent.setHp(opponent.getHp() - neutralDamage);
            }
            case "fire" -> {
                System.out.println(opponent.getName() + " loses" + reducedDamage + " hp");
                opponent.setHp(opponent.getHp() - reducedDamage);
            }
        }
        System.out.println(opponent.getName() + " has " + opponent.getHp() + " hp left");
    }

}



