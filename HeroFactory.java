public class HeroFactory {
    public static Hero createHero(String type, String name) {
        return switch (type.toLowerCase()) {
            case "warrior" -> new ConcreteHero(name, "Warrior", 120, new MeleeAttack());
            case "mage" -> new ConcreteHero(name, "Mage", 90, new MagicAttack());
            case "archer" -> new ConcreteHero(name, "Archer", 100, new RangedAttack());
            default -> throw new IllegalArgumentException("Unknown hero type: " + type);
        };
    }
}