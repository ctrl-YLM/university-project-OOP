
public class PokeBall extends Item{
	// Attributes
	private BallType ballType;
		
	public enum BallType {
		REGULAR_BALL,
		GREAT_BALL,
		ULTRA_BALL,
		MASTER_BALL
	}
	
	// Constructor
	public PokeBall(int quantity, String description, PokeBall.BallType ballType) {
		super(quantity, description);
		this.ballType = ballType;
		
	}
	
	// Getter & setter
	public BallType getBallType() {
		return ballType;
	}

	public void setBallType(BallType ballType) {
		this.ballType = ballType;
	}

	@Override
	public void use(Pokemon target) {
	System.out.println("Used a " + this.ballType.name().replace("_", " ") + "!");	
		
	}
	
	@Override
	public String toString() {
		return this.ballType.name().replace("_", " ");
	}

}
