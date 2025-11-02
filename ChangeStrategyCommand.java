public class ChangeStrategyCommand implements Command {
    private final Hero hero; private final AttackStrategy strat;
    
    public ChangeStrategyCommand(Hero h, AttackStrategy s) { 
        hero = h; strat = s; 
    }

    @Override
    public void execute() { 
        hero.setAttackStrategy(strat); 
    }
}