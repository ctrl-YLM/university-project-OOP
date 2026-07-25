import java.time.LocalTime;

public class Battle {
	// Attributes
	private Pokemon playerPokemon;
	private Pokemon opponentPokemon;
	private int battleScore;
	private StringBuilder battleLog;
	private LocalTime battleTime;
	private boolean isBattleActive;

	// Constructor
	public Battle(Pokemon playerPokemon, Pokemon opponentPokemon) {		
		this.playerPokemon = playerPokemon;
		this.opponentPokemon = opponentPokemon;
		this.battleScore = 0;
		this.battleLog = new StringBuilder();
		this.battleTime = LocalTime.now(); // to records the current time
		this.isBattleActive = true;
	}
	
	// Methods
	// To starts the battle and handles the turn-based attacks
	public void startBattle() {
		System.out.println("A wild " + opponentPokemon.getName() + " has appeared!");
		System.out.println("Go, " + playerPokemon.getName() + "!");
		System.out.println("Battle started between " + playerPokemon.getName() + " and " + opponentPokemon.getName());
	  
		while (!playerPokemon.isDefeated() && !opponentPokemon.isDefeated()) {
			// Player's turn to choose a move
			Move playersMove = playerPokemon.getMoves()[0];
			playerPokemon.attack(playersMove, opponentPokemon);
			updateLog(playerPokemon.getName() + " attacked " + opponentPokemon.getName() + " with " + playersMove.getName());
			
			// Check if opponent is defeated after attack
			if (opponentPokemon.isDefeated()) {
				System.out.println(opponentPokemon.getName() + " is defeated! You won the battle!");
				battleScore += 100;
				endBattle();
				return;
			}
	
			// Opponent's turn to move
			Move opponentsMove = opponentPokemon.getMoves()[0];
			opponentPokemon.attack(opponentsMove, playerPokemon);
			updateLog(opponentPokemon.getName() + " attacked " + playerPokemon.getName() + " with " + opponentsMove.getName());
			System.out.println(opponentPokemon.getName() + " used " + opponentsMove.getName() + "!");
			
			//check if player is defeated after the attack
			if(playerPokemon.isDefeated()) {
				System.out.println(playerPokemon.getName() + " is defeated! You lost the battle!");
				endBattle();
				return;
			}
		}
	}
	
	 private void endBattle() {
	       this.isBattleActive = false;
	       updateLog("Battle ended at: " + LocalTime.now());
	   }
	   private void updateLog(String entry) {
	       battleLog.append(entry).append("\n");
	   }
	   public Pokemon getPlayerPokemon() {
	       return playerPokemon;
	   }
	   public void setPlayerPokemon(Pokemon playerPokemon) {
	       this.playerPokemon = playerPokemon;
	   }
	   public Pokemon getOpponentPokemon() {
	       return opponentPokemon;
	   }
	   public void setOpponentPokemon(Pokemon opponentPokemon) {
	       this.opponentPokemon = opponentPokemon;
	   }
	   public int getBattleScore() {
	       return battleScore;
	   }
	   public void setBattleScore(int battleScore) {
	       this.battleScore = battleScore;
	   }
	   public String getBattleLog() {
	       return battleLog.toString();
	   }
	   public LocalTime getBattleTime() {
	       return battleTime;
	   }
	   public boolean isBattleActive() {
	       return isBattleActive;
	   }
	}

/*	
	// To allow the player to manually exist or surrender the battle before it is over
	public void quitBattle() {
	   this.isBattleActive = false;
	   updateLog("Player quit the battle.");
	   System.out.println("You have surrended the battle.");
	}
	
	// To check the battle should end
	public boolean checkBattleEnd() {
	   return playerPokemon.isDefeated() || opponentPokemon.isDefeated();
	}
	
	// To allow the player to use an item on their pokemon during the battle
	public void useItem(Item item) {
	   item.use(playerPokemon); // assume the item can be used on playerPokemon
	   updateLog("Used item on " + playerPokemon.getName());
	}
	
	// Adds a timestamped message to the battle log
	private void updateLog(String log) {
	   battleLog += "[" + LocalTime.now() + "] " + log + "\n";
	}
	
}
*/

