import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private ArrayList<Item> items;

    private ArrayList<Item> loadItems(String fileName) throws IOException {
    ArrayList<Item> items = new ArrayList<Item>();
    Scanner fileScanner = new Scanner(new File(fileName));

    while (fileScanner.hasNextLine()) {
        String line = fileScanner.nextLine();
        String[] parts = line.split(",");

        String name = parts[0];
        int value = Integer.parseInt(parts[1]);
        int minXP = Integer.parseInt(parts[2]);

        items.add(new Item(name, value, minXP));
    }

    fileScanner.close();
    return items;
}

public Game() throws IOException{
    this.items = loadItems("data/items.csv");

    for(int i = 0; i < items.size(); i++){
        System.out.println(items.get(i).getName());
    }

}

}
