public class Main {
   public static void main(String[] args) {
	   // Create a player instance
	   PlayerProfile player = new PlayerProfile("Yohan");
	   
	   // Create a default starting Pokemon
	   Move[] pikachuMoves= {
    		   new Move("Thunder Shock", 40, Type.ELECTRIC),
    		   new Move("Charge", 30, Type.ELECTRIC)
       };
	   Pokemon pikachu = new Pokemon("Pikachu", Type.ELECTRIC, 100, 55, 40, pikachuMoves, Pokemon.Rarity.COMMON);

	   
	   // Add the Pokemon to Player's disk
       player.addPokemon(pikachu);
       
       // Add item to Player's inventory?
       
       // Use item against opponent pokemon?
       
       // Have to modify the pokemons stats & type to demo the catch
       
       // Create & start game
	   Game pokemonGaOleGame = new Game(player); 
       pokemonGaOleGame.startGame();          
   }
}

