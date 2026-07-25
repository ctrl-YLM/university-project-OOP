import java.util.ArrayList;

public class Player {
	// Attributes
   private String name;
   private ArrayList<Pokemon> disk;
   private ArrayList<Item> inventory;
  
   // Constructor
   public Player(String name) {
       this.name = name;
       this.disk = new ArrayList<>();
       this.inventory = new ArrayList<>();
   }
   
   // Getters & setters
   public String getName() {
       return name;
   }
   
   public void setName(String name) {
       this.name = name;
   }
   
   
   public ArrayList<Pokemon> getDisk() {
       return disk;
   }
   
   public void setDisk(ArrayList<Pokemon> disk) {
       this.disk = disk;
   }
   
   
   public ArrayList<Item> getInventory() {
       return inventory;
   }
   
   public void setInventory(ArrayList<Item> inventory) {
       this.inventory = inventory;
   }
   
   // Methods
   // To add a Pokemon
   public void addPokemon(Pokemon p) {
       disk.add(p);
       System.out.println(p.getName() + " added to your disk!");
   }
   
   // To remove a Pokemon
   public void removePokemon(Pokemon p) {
       if (disk.remove(p)) {
           System.out.println(p.getName() + " removed from your disk.");
       } else {
           System.out.println(p.getName() + " not found in your disk.");
       }
   }
   
   // To select Pokemon for battle
   public Pokemon selectPokemonForBattle() {
       if (disk.isEmpty()) {
           System.out.println("You have no Pokemon to battle with.");
           return null;
       }
       return disk.get(0);
   }
   
   // Use an item on a Pokemon
   public void useItem(Item item, Pokemon target) {
       if (inventory.contains(item) && item.getQuantity() > 0) {
           item.use(target);
           item.decreaseQuantity(); //
           System.out.println("Used " + item.getDescription() + " on " + target.getName());
       } else {
           System.out.println("Item not found or quantity is zero.");
       }
   }
  
}

