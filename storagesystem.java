import java.io.*;
import java.util.ArrayList;

public class storagesystem {
    
    private static final String FILE_NAME = "savegame_rpg.dat";
    public static void saveGame(ArrayList<enemy> monsterdata) {

        try {
            FileOutputStream fileOut = new FileOutputStream(FILE_NAME);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            out.writeObject(monsterdata);
            out.close();
            fileOut.close();

            System.out.println("[SYSTEM] Game saved successfully!");
        } catch (IOException e) {
            System.out.println("[SYSTEM] Error occurred while saving the game: " + e.getMessage());
            e.printStackTrace();
        }

    }

    public static ArrayList<enemy> loadgame() {
       ArrayList<enemy> dataloaded = new ArrayList<>();
        try {
            FileInputStream fileIn = new FileInputStream(FILE_NAME);
            ObjectInputStream in = new ObjectInputStream(fileIn);

            dataloaded = (ArrayList<enemy>) in.readObject();
            in.close();
            fileIn.close();

            System.out.println("[SYSTEM] Game loaded successfully!");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("[SYSTEM] No saved data. Starting a new game.");
        }

        return dataloaded;
        
    }
}
