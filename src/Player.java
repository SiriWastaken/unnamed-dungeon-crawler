
import java.util.ArrayList;

public class Player {
    private int health = 256;
    private int XP = 0;
    private ArrayList<Item> backpack = new ArrayList<>();

    // CHANGE LATER IF NEED BE!
    private int backapckLimit = 32;

    public Player() {
    }

    public int getHealth() {
        return this.health;
    }

    public int getXP() {
        return this.XP;
    }

    public void addXP(int amount) {
        this.XP += amount;

    }

    public void takeDamage(int amount) {
      this.health -= amount;
      if(this.health <= 0) this.health = 0;
    }

    public void heal(int amount) {
        this.health += amount;
        if(this.health >= 256) this.health = 256;
    }

    public boolean addItem(Item item) {

        if (backpack.size() >= backapckLimit)
            return false;
        else
            backpack.add(item);
        return true;

    }

    public boolean removeItem(Item item) {

        return backpack.remove(item);
    }

}
