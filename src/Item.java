public class Item {
    private String name;
    private int value;
    private int minXP;

    public Item(String name, int value, int minXP) {
        this.name = name;
        this.value = value;
        this.minXP = minXP;
    }

    public String getName(){
        return this.name;
    }

    public int getValue(){
        return this.value;
    }
 
    public int getMinXP(){
        return this.minXP;
    }

}