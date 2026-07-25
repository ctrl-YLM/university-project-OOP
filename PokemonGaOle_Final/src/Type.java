
public enum Type {
	FIRE,
	WATER,
	ELECTRIC,
	GRASS,
	ICE;
	
	// method to get the effectiveness of pokemon type against another
	public double getEffectiveness(Type otherType) {
		if (
			this == FIRE && otherType == GRASS || 
			this == FIRE && otherType == ICE || 
			this == WATER && otherType == FIRE ||
			this == ELECTRIC && otherType == WATER ||
			this == GRASS && otherType == WATER ||
			this == ICE && otherType == GRASS) {
			
			return 2.0; // SUPER EFFECTIVE
			
		} else if (
			this == FIRE && otherType == WATER || 
			this == FIRE && otherType == FIRE ||
			this == WATER && otherType == WATER ||
			this == WATER && otherType == GRASS ||
			this == ELECTRIC && otherType == ELECTRIC ||
			this == ELECTRIC && otherType == GRASS ||
			this == GRASS && otherType == FIRE ||
			this == GRASS && otherType == GRASS ||
			this == ICE && otherType == FIRE ||
			this == ICE && otherType == WATER) {
			
			return 0.5; // NOT VERY EFFECTIVE
			
		} else {
			return 1.0; // NORMAL EFFECT
		}
		
		
	}
}
/* EFFECTIVENESS:
 * (ATTACKER & DEFENDER)
 * FIRE & FIRE = NOT VERY EFFECTIVE #
 * FIRE & WATER = NOT VERY EFFECTIVE #
 * FIRE & ELECTRIC = NORMAL EFFECT 
 * FIRE & GRASS = SUPER EFFECTIVE #
 * FIRE & ICE = SUPER EFFECTIVE #
 * 
 * WATER & FIRE = SUPER EFFECTIVE #
 * WATER & WATER = NOT VERY EFFECTIVE #
 * WATER & ELECTRIC = NORMAL EFFECT 
 * WATER & GRASS = NOT VERY EFFECTIVE #
 * WATER & ICE = NORMAL EFFECT 
 * 
 * ELECTRIC & FIRE = NORMAL EFFECT
 * ELECTRIC & WATER = SUPER EFFECTIVE #
 * ELECTRIC & ELECTRIC = NOT VERY EFFECTIVE #
 * ELECTRIC & GRASS = NOT VERY EFFECTIVE #
 * ELECTRIC & ICE = NORMAL EFFECT
 * 
 * GRASS & FIRE = NOT VERY EFFECTIVE #
 * GRASS & WATER = SUPER EFFECTIVE #
 * GRASS & ELECTRIC = NORMAL EFFECT
 * GRASS & GRASS = NOT VERY EFFECTIVE #
 * GRASS & ICE = NORMAL EFFECT
 * 
 * ICE & FIRE = NOT VERY EFFECTIVE #
 * ICE & WATER = NOT VERY EFFECTIVE #
 * ICE & ELECTRIC = NORMAL EFFECT
 * ICE & GRASS = SUPER EFFECTIVE #
 * ICE & ICE = NORMAL EFFECT
 */
