import java.util.ArrayList;
public class PlayerProfile extends Player {
   private ArrayList<String> battleHistory;
   // Constructor
   public PlayerProfile(String name) {
       super(name);
       this.battleHistory = new ArrayList<>();
   }
   // Add opponent Pokemon name to battle history
   public void addToBattleHistory(Pokemon opponentPokemon) {
       if (opponentPokemon != null) {
           battleHistory.add(opponentPokemon.getName());
           System.out.println("Added opponent: " + opponentPokemon.getName());
       }
   }
   // Get battle history
   public ArrayList<String> getBattleHistory() {
       return battleHistory;
   }
   // Set battle history
   public void setBattleHistory(ArrayList<String> battleHistory) {
       this.battleHistory = battleHistory;
   }
   // Display battle history
   public void displayBattleHistory() {
       System.out.println("Battle History:");
       if (battleHistory.isEmpty()) {
           System.out.println("- No battles recorded.");
       } else {
           for (String name : battleHistory) {
               System.out.println("- Fought against: " + name);
           }
       }
   }
   // toString override
   @Override
   public String toString() {
       return "=== Player Profile ===\n"
            + "Name: " + getName() + "\n"
            + "Pokémon Caught: " + getDisk().size() + "\n"
            + "Items in Inventory: " + getInventory().size() + "\n"
            + "Battles Fought: " + battleHistory.size();
   }
}
