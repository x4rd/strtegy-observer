import java.util.*;

public abstract class Hero {
    protected String name;
    protected String type;
    protected int health;
    protected AttackStrategy attackStrategy;
    protected final List<HeroObserver> observers = new ArrayList<>();
    protected final List<String> activeBuffs = new ArrayList<>(); // 🔹 CHANGED: added buff tracking

    protected Hero(String name, String type, int health, AttackStrategy strat) {
        this.name = name;
        this.type = type;
        this.health = health;
        this.attackStrategy = strat;
    }

    public String getName() {  
        return name; 
    }
    public String getType() {  
        return type; 
    }
    public int getHealth() {   
        return health; 
    }
    public boolean isAlive() { 
        return health > 0; 
    }

    public void registerObserver(HeroObserver obs) { 
        observers.add(obs); 
    }
    public void removeObserver(Class<? extends HeroObserver> obsClass) { 
        observers.removeIf(o -> o.getClass().equals(obsClass)); 
    }
    public void clearObservers() { 
        observers.clear(); 
    }

    protected void notifyObservers(String message) {
        for (HeroObserver o : new ArrayList<>(observers)) {
            try { o.onNotify(message); } catch (Exception ignored) {}
        }
    }

    public void setAttackStrategy(AttackStrategy strat) {
        this.attackStrategy = strat;
        if (strat instanceof MeleeAttack) this.type = "Warrior";
        else if (strat instanceof RangedAttack) this.type = "Archer";
        else if (strat instanceof MagicAttack) this.type = "Mage";
        notifyObservers(name + " switched to " + this.attackStrategy.typeName() + " (" + type + ")");
    }

    public void attack(Hero target) {
        int base = attackStrategy.damage();
        int actual = target.takeDamage(base);
        notifyObservers(name + " (" + type + ") attacks " + target.getName()
                + " with " + attackStrategy.typeName() + " for " + actual + " damage (base " + base + ").");
    }

    public int takeDamage(int baseDamage) {
        int applied = Math.max(0, baseDamage);
        this.health -= applied;
        if (this.health < 0) this.health = 0;
        notifyObservers(name + " takes " + applied + " damage. Remaining HP: " + this.health);
        if (this.health == 0) notifyObservers(name + " has fallen!");
        return applied;
    }

    public String getFullStatus() {
        String buffs = activeBuffs.isEmpty() ? "" : " Buffs: " + activeBuffs;
        return name + " <" + type + "> HP:" + health + (isAlive() ? "" : " [DEAD]") + buffs;
    }
}