public abstract class HeroDecorator extends Hero {
    protected final Hero wrapped;

    protected HeroDecorator(Hero wrapped) {
        super(wrapped.getName(), wrapped.getType(), wrapped.getHealth(), wrapped.attackStrategy);
        this.wrapped = wrapped;
        this.activeBuffs.addAll(wrapped.activeBuffs); // 🔹 CHANGED: keep buffs
    }

    @Override
    public void registerObserver(HeroObserver obs) { 
        wrapped.registerObserver(obs); 
    }
    @Override
    public void removeObserver(Class<? extends HeroObserver> obsClass) { 
        wrapped.removeObserver(obsClass); 
    }
    @Override
    public void clearObservers() {
         wrapped.clearObservers(); 
    }

    @Override
    public void setAttackStrategy(AttackStrategy strat) { 
        wrapped.setAttackStrategy(strat); 
    }

    @Override public String getName() {  
        return wrapped.getName(); 
    }
    @Override public String getType() {  
        return wrapped.getType(); 
    }
    @Override public int getHealth() {   
        return wrapped.getHealth(); 
    }
    @Override public boolean isAlive() { 
        return wrapped.isAlive(); 
    }

    @Override
    protected void notifyObservers(String message) { 
        wrapped.notifyObservers(message); 
    }

    @Override
    public String getFullStatus() { 
        return wrapped.getFullStatus(); 
    }

    @Override public void attack(Hero target) { 
        wrapped.attack(target); 
    }
    @Override public int takeDamage(int baseDamage) { 
        return wrapped.takeDamage(baseDamage); 
    }
}