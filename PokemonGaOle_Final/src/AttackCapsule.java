public class AttackCapsule extends Item {
   private int attackBoost;
   public AttackCapsule(int quantity, String description, int attackBoost) {
       super(quantity, description);
       this.attackBoost = attackBoost;
   }
   public void use(Pokemon target) {
       if (getQuantity() > 0) {
           System.out.println("Using Attack Capsule on " + target.getName() + "!");
           target.setAttackStat(target.getAttackStat() + attackBoost);
           System.out.println(target.getName() + "'s attack increased by " + attackBoost + "!");
           decreaseQuantity();
       } else {
           System.out.println("No Attack Capsules left!");
       }
   }
   public int getAttackBoost() {
       return attackBoost;
   }
   public void setAttackBoost(int attackBoost) {
       this.attackBoost = attackBoost;
   }
   public String toString() {
       return super.toString() + " | Attack Boost: +" + attackBoost;
   }
}

