public class MeleeAttack implements AttackStrategy {
    @Override
    public int damage() { 
        return 20; 
    }
    @Override
    public String typeName() { 
        return "Melee"; 
    }
}