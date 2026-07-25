import java.util.*;
import java.util.Scanner;

public class Game {
	// Attributes
   private PlayerProfile player;
   private String stage;
   private ArrayList<Pokemon> displayDisk;
   private Scanner scanner;
  
   // Constructor
   public Game(PlayerProfile player) {
       this.player = player;
       this.displayDisk = player.getDisk(); // assuming getDisk() returns caught Pokémon
       this.stage = "Forest"; // example stage
       this.scanner = new Scanner(System.in);
   }
   
   // Methods
   // To start the game and show a welcome message
   public void startGame() {
       System.out.println("Welcome to Pokémon GaOle!");
       showMainMenu();
   }
   
   public void showMainMenu() {
	   String choice;
	   
	   do {
		   System.out.println("\n --- MAIN MENU ---");
		   System.out.println("1. Battle and Catch Mode");
		   System.out.println("2. View Pokemon Disk");
		   System.out.println("3. Display Player Profile");
		   System.out.println("4. Quit");
		   System.out.println("Enter selection: ");
		   
		   choice = scanner.nextLine();
		   handleMenuChoice(choice);
		   
	   } while (!choice.equals("4"));
	   
	   scanner.close();
   }
   
   private void handleMenuChoice(String choice) {
	   switch (choice) {
	   case "1":
		   startBattleAndCatchMode();
		   break;
	   
	   case "2":
		   displayDisk();
		   break;
	   
	   case "3":
		   displayPlayerProfile();
		   break;
		   
	   case "4":
		   System.out.println("Thank you for playing!");
		   break;
	
	   default:
		   System.out.println("Invalid choice. Please try again.");
		   break;
	
	   }
   }
   
   
   // To display pokemons that are currently available in the current page
   public void displayAvailablePokemon() {
       System.out.println("Wild Pokémon appearing in " + stage + ":");
       
       // Example dummy data (pokemons)
       Move[] glaceonMoves = {
			   new Move("Blizzard", 60, Type.ICE),
			   new Move("Snowscape", 40, Type.ICE)
	   };
	   Pokemon p1 = new Pokemon("Glaceon", Type.ICE, 150, 84, 78, glaceonMoves, Pokemon.Rarity.RARE);
      
       
       Move[] charizardMoves = {
    		   new Move("Flamethrower", 90, Type.FIRE),
    		   new Move("Roost", 60, Type.FIRE)
       };
      
       Pokemon p2 = new Pokemon("Charizard", Type.FIRE, 150, 84, 78, charizardMoves, Pokemon.Rarity.RARE);
       
       System.out.println("- " + p1.getName());
       System.out.println("- " + p2.getName());
   }
   
   // To display Player Profile
   public void displayPlayerProfile() {
	   System.out.println(player.toString());
	   player.displayBattleHistory();
   }
   
   // To start the Battle and Catch game mode
   public void startBattleAndCatchMode() {
       System.out.println("Starting Battle and Catch Mode..."); 
       
       displayAvailablePokemon();
       
       if (player.getDisk().isEmpty()) {
    	   System.out.println("You don't have any Pokemon to battle with!");
    	   return;
       }
       
       // 1. Encounter a wild Pokemon
       Move[] squirtleMoves = {
    		   new Move("Water Gun", 74, Type.WATER),
    		   new Move("Withdraw", 60, Type.WATER)
       };
       
       Pokemon wildPokemon = new Pokemon("Squirtle", Type.WATER, 150, 60, 30, squirtleMoves, Pokemon.Rarity.COMMON);
 
       
      // 2. Start a battle with the player's first Pokemon
       Pokemon playerPokemon = player.getDisk().get(0);
       Battle battle = new Battle(playerPokemon, wildPokemon);
       battle.startBattle();
       
      // 3. CHeck battle outcome & attempt catch
       if (wildPokemon.isDefeated()) {
    	   System.out.println(wildPokemon.getName() + " is too weak to catch!");   
       } else {
    	   System.out.println(wildPokemon.getName() + " is weakened. Try and catch it!");
    	   // Use the first PokeBall from the Player's inventory
    	   PokeBall pokeball = new PokeBall(1, "Basic ball", PokeBall.BallType.REGULAR_BALL);
    	   Catch catchAttempt = new Catch(player, wildPokemon, pokeball);
    	   catchAttempt.throwBall();
       }
   }
   
   // to display the player's pokemon collection
   public void displayDisk() {
       System.out.println("Your Pokémon Disk:");
       if (displayDisk != null) {
	       for (Pokemon p : displayDisk) {
	           System.out.println("- " + p.getName() + " (" + p.getType() + ")");
	           
	       }
       } 

   }
}

