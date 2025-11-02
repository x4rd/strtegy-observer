public class AttackCommand implements Command {
    private final Hero attacker, target;

    public AttackCommand(Hero a, Hero t) { 
        attacker = a; target = t; 
    }

    @Override
    public void execute() { 
        attacker.attack(target); 
    }
}