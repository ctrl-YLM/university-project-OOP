import java.util.Random;

public class Catch {
	// Attributes
   private Player player;
   private Pokemon wildPokemon;
   private PokeBall ballUsed; 
   
   // Constructor
   public Catch(Player player, Pokemon wildPokemon, PokeBall ballUsed) {
       this.player = player;
       this.wildPokemon = wildPokemon;
       this.ballUsed = (PokeBall) ballUsed;
   }
   
   // Methods
   // To Throw Ball
   public void throwBall() {
       System.out.println(player.getName() + " throws a " + ballUsed.toString() + "!");
       if (attemptCatch()) {
           System.out.println("You caught " + wildPokemon.getName() + "!");
           player.addPokemon(wildPokemon);
       } else {
           System.out.println("Oh no! " + wildPokemon.getName() + " escaped!");
       }
   }
   
   // To calculate the catch rate success
   public boolean attemptCatch() { //Create a random number between 0 and 99 (for determining whether Pokemon is caught or not)
       Random rand = new Random();
       int chance = rand.nextInt(100);
       int baseChance; //Basic capture probability determined by ball performance
       
       switch (ballUsed.getBallType()) {
           case MASTER_BALL:
               return true;
           case ULTRA_BALL:
               baseChance = 80;
               break;
           case GREAT_BALL:
               baseChance = 60;
               break;
           case REGULAR_BALL:
           default:
               baseChance = 40;
               break;
       }
       switch (wildPokemon.getRarity()) {
           case COMMON://Easy to catch +20%
               baseChance += 20;
               break;
               
           case RARE://No change
               baseChance += 0;
               break;
               
           case LEGENDARY://Difficult
               baseChance -= 30; //-30%
               break;
       }
       return chance < baseChance;
   }
   
   
   /* ball (poke ball 40%) + pokemon(common +20%) = 60%
    * chance(int chance = rand.nextInt(100);) =  under 60 then success!!
    */
   
   public void displayCatch() {
       System.out.println("Catch Attempt Summary:");
       System.out.println("Player: " + player.getName());
       System.out.println("Wild Pokemon: " + wildPokemon.getName());
       System.out.println("Used Ball: " + ballUsed.toString());
   }
}
