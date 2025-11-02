public class MagicAttack implements AttackStrategy {
    @Override
    public int damage() { 
        return 25; 
    }
    @Override
    public String typeName() { 
        return "Magic"; 
    }
}