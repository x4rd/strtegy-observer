public class StrengthDecorator extends HeroDecorator {
    private final int extra;
    public StrengthDecorator(Hero wrapped) {
        super(wrapped);
        this.extra = 10;
        wrapped.notifyObservers(wrapped.getName() + " gained Strength buff (+ " + extra + " damage).");
        wrapped.activeBuffs.add("Strength");
    }

    @Override
    public void attack(Hero target) {
        int base = wrapped.attackStrategy.damage();
        int boosted = base + extra;
        int applied = target.takeDamage(boosted);
        wrapped.notifyObservers(wrapped.getName() + " attacks " + target.getName() + " with boosted damage " + applied + " (base " + base + ").");
    }
}