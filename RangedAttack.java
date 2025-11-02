public class RangedAttack implements AttackStrategy {
    @Override
    public int damage() { 
        return 15;
    }
    @Override
    public String typeName() { 
        return "Ranged"; 
    }
}