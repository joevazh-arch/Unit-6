public class Pokemon {
    private String species;
    private String type;
    private int maxHealth;
    private int currentHealth;
    private int attack;
    private Pokemon friend;
    private int koCount;
    

    public int getKoCount() {
        return koCount;
    }

    public void setKoCount(int koCount) {
        this.koCount = koCount;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }
    
    public Pokemon getFriend() {
        return friend;
    }

    public void setFriend(Pokemon friend) {
        this.friend = friend;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getCurrentHealth() {
        return this.currentHealth;
    }

    public void setCurrentHealth(int currentHealth) {
        if (currentHealth > maxHealth){
            this.currentHealth = maxHealth;
        }
        else if (currentHealth <= 0){
            this.currentHealth = 0;
            koCount++;
        } 
        else{
            this.currentHealth = currentHealth;
        }

        
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void takeDamage (int damage){
        this.setCurrentHealth(this.getCurrentHealth() - damage);
    }

    public void heal (int boost){
        this.setCurrentHealth(this.getCurrentHealth() + boost);
    }

    public boolean isConscious(){
        return this.getCurrentHealth() > 0;
    }

    public boolean isFriend(Pokemon friend){
        if (this.getType().equals(friend.getType())){
            return true;
        }
        return false; 
    }

    public Pokemon (String species, String type, int maxHealth, int attack){
       this.species = species;
       this.type = type;
       this.maxHealth = maxHealth;
       this.currentHealth = maxHealth;
       this.attack = attack;

    }

    public Pokemon (String species, String type, int maxHealth, int attack, Pokemon friend){
       this.species = species;
       this.type = type;
       this.maxHealth = maxHealth;
       this.currentHealth = maxHealth;
       this.attack = attack;
       this.friend = friend;

    }

    public void interact (Pokemon pokemon){
        if (this.isFriend(pokemon) && !pokemon.isConscious()){
            pokemon.setCurrentHealth(this.getMaxHealth()/4);
            System.out.println(this.getSpecies() + " helps the unconscious " + pokemon.getSpecies() + ".");
            System.out.println(pokemon.getSpecies() + " is healed by " + pokemon.getCurrentHealth() + ".");
            System.out.println(pokemon.getSpecies() + " has " + pokemon.getCurrentHealth() + " health left.");
        }else if (!this.isFriend(pokemon) && !pokemon.isConscious()){
            System.out.println(this.getSpecies() + " leaves " + pokemon.getSpecies() + " alone.");
        }else if (!this.isFriend(pokemon) && pokemon.isConscious()){
            //System.out.println("pokemon name is "+pokemon.getSpecies() + "pokemon's health is " + pokemon.getCurrentHealth());
        
            pokemon.takeDamage(attack);
            //pokemon.setCurrentHealth((pokemon.getCurrentHealth() - this.getAttack()));
            this.takeDamage(pokemon.getAttack()/2);
            //this.setCurrentHealth(this.getCurrentHealth()-(pokemon.getAttack())/2);
            System.out.println(this.getSpecies() + " attacks " + pokemon.getSpecies() + ".");
            System.out.println(pokemon.getSpecies() + " took " + this.getAttack() + " damage.");
            if (!pokemon.isConscious()){
                System.out.println(pokemon.getSpecies() + " was knocked unconscious.");
            } 
            else {
                System.out.println(pokemon.getSpecies() + " has " + (pokemon.getCurrentHealth()) + " health left.");
            }
            System.out.println(this.getSpecies() + " has " + (this.getCurrentHealth()) + " health left.");
        }
    }

    public static void main(String[] args) {
        Pokemon pikachu = new Pokemon ("Pikachu", "Electric", 35, 28);
        Pokemon squirtle = new Pokemon("Squirtle", "Water", 44, 25);
        Pokemon charizard = new Pokemon ("Charizard", "Fire", 78, 42);
        Pokemon charmander = new Pokemon ("Charmander", "Fire", 38, 26, charizard);
        charizard.setFriend(charmander);

        charmander.interact(pikachu);
        squirtle.interact(charmander);
        charizard.interact(squirtle);
        pikachu.interact(squirtle);
        charizard.interact(charmander);
        charmander.interact(charizard);
        pikachu.interact(charmander);
        System.out.println("Total knockouts: " + (pikachu.getKoCount() + squirtle.getKoCount() + charizard.getKoCount() + charmander.getKoCount()));
//Charmander attacks Pikachu
// Pikachu took 26 damage
// Pikachu has 9 health left
// Charmander took 14 damage
// Charmander has 24 health left
// Squirtle attacks Charmander
// Charmander took 25 damage
// Charmander was knocked unconscious
// Squirtle took 13 damage
// Squirtle has 31 health left
// Charizard attacks Squirtle
// Squirtle took 42 damage
// Squirtle was knocked unconscious
// Charizard took 12 damage
// Charizard has 66 health left
// Pikachu leaves the unconscious Squirtle alone
// Charizard helps the unconscious Charmander
// Charmander healed by 19
// Charmander has 19 health left
// Charmander is friends with Charizard
// Pikachu attacks Charmander
// Charmander took 28 damage
// Charmander was knocked unconscious
// Pikachu took 13 damage
// Pikachu was knocked unconscious
// Total knockouts: 4

    }
}
