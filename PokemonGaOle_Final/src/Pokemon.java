
public class Pokemon {
	// Attributes
	private String name;
	private Type type;
	private int HP;
	private int attackStat;
	private int defenseStat;
	private Move[] moves;
	private Rarity rarity;
	
	// The rarity categories of Pokemon
	public enum Rarity {
		COMMON,
		RARE,
		LEGENDARY
	}
	
	// Constructor 
	public Pokemon(String name, Type type, int HP, int attackStat, int defenseStat, Move[] moves, Rarity rarity) {
		this.name = name;
		this.type = type;
		this.HP = HP;
		this.attackStat = attackStat;
		this.defenseStat = defenseStat;
		this.moves = moves;
		this.rarity = rarity;
	}
	
	// Getters & setters
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	
	public Type getType() {
		return type;
	}
	
	public void setType(Type type) {
		this.type = type;
	}

	
	public int getHP() {
		return HP;
	}
	
	public void setHP(int hP) {
		this.HP = hP;
	}
		
	
	public int getAttackStat() {
		return attackStat;
	}

	public void setAttackStat(int attackStat) {
		this.attackStat = attackStat;
	}

	
	public int getDefenseStat() {
		return defenseStat;
	}

	public void setDefenseStat(int defenseStat) {
		this.defenseStat = defenseStat;
	}


	public Rarity getRarity() {
		return rarity;
	}

	public void setRarity(Rarity rarity) {
		this.rarity = rarity;
	}

	
	public Move[] getMoves() {
		return moves;
	}

	public void setMoves(Move[] moves) {
		this.moves = moves;
	}


	// Methods
	// To attack
	public int attack(Move move, Pokemon defender) {
		int rawDamage = (int) (move.getPower() * (this.attackStat / 100.0));
		
		return defender.defense(rawDamage, move);
	}
	
	// To defend
	public int defense(int rawDamage, Move attackersMove) {
		double effectiveness = attackersMove.getType().getEffectiveness(this.getType());
		
		int finalDamage = (int) (rawDamage * effectiveness * (1.0- (this.defenseStat / 100.0)));
		
		if (finalDamage < 0) {
			finalDamage = 0;
		}
		
		this.HP -= finalDamage;
		System.out.println(this.name + " took " + finalDamage + " damage!");
		
		return finalDamage;
	}
	
	// Pokemon is defeated
	public boolean isDefeated() {
		return this.HP <= 0;
	}
	
}
