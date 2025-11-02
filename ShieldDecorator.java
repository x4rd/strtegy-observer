public class ShieldDecorator extends HeroDecorator {
    private final double reductionFactor;

    public ShieldDecorator(Hero wrapped) {
        super(wrapped);
        this.reductionFactor = 0.7;
        wrapped.notifyObservers(wrapped.getName() + " equipped a shield (incoming damage reduced).");
        wrapped.activeBuffs.add("Shield");
    }

    @Override
    public int takeDamage(int baseDamage) {
        int reduced = (int) Math.ceil(baseDamage * reductionFactor);
        int applied = wrapped.takeDamage(reduced);
        wrapped.notifyObservers(wrapped.getName() + " shield reduced damage from " + baseDamage + " to " + applied + ".");
        return applied;
    }
}