
public class DefenseCapsule extends Item {
	 private int defenseBoost;
	   public DefenseCapsule(int quantity, String description, int defenseBoost) {
	       super(quantity, description);
	       this.defenseBoost = defenseBoost;
	   }
	   public void use(Pokemon target) {
	       if (getQuantity() > 0) {
	           System.out.println("Using Defense Capsule on " + target.getName() + "!");
	           target.setDefenseStat(target.getDefenseStat() + defenseBoost);
	           System.out.println(target.getName() + "'s defense increased by " + defenseBoost + "!");
	           decreaseQuantity();
	       } else {
	           System.out.println("No Defense Capsules left!");
	       }
	   }
	   public int getDefenseBoost() {
	       return defenseBoost;
	   }
	   public void setDefenseBoost(int defenseBoost) {
	       this.defenseBoost = defenseBoost;
	   }
	   public String toString() {
	       return super.toString() + " | Defense Boost: +" + defenseBoost;
	   }


}
