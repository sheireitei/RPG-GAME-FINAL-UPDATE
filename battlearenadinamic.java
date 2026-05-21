import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class battlearenadinamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<enemy> monsterWave = new ArrayList<>();
        monsterWave.add(new slime());
        monsterWave.add(new dragon());
        monsterWave.add(new slime());
        monsterWave.add(new undead());

        System.out.println("=============================================");
        System.out.println("           ARENA RPG: MONSTER WAVE ");
        System.out.println("=============================================");
        System.out.println(" WATCH OUT! A group of monsters ambushes you! ");

        boolean isPlaying = true;

        while (isPlaying && !monsterWave.isEmpty()) {
            System.out.println("\n--- MONSTER'S STATUS ---");

            for (int i = 0; i < monsterWave.size(); i++) {

                enemy m = monsterWave.get(i);

                    System.out.println((i + 1) + ". "
                    + m.enemyName
                    + " (HP: "
                    + m.healthPoint + ")");

                }
                    System.out.println("----------------------------------------------");
                    System.out.println("5.[SAVE GAME] Save your progress");
                    System.out.println("6.[LOAD GAME] Load your previous save");
                    System.out.println("0. Escape from the battle");
                    System.out.println("\nChoose a target (1-" + monsterWave.size() + ") or 0 to escape");

            try {

                int pilihanTarget = input.nextInt();

                if (pilihanTarget == 0) {

                    System.out.println("\nYou escaped from the battle");

                    isPlaying = false;
                    continue;
                } else if (pilihanTarget == 5) {
                    try (ObjectOutputStream oos = new ObjectOutputStream(
                        new FileOutputStream("savegame_rpg.dat"))) {

                            oos.writeObject(monsterWave);
                            System.out.println(">>>> GAME SAVED! <<<<");
                        } catch (IOException e) {
                            System.out.println(">>>> ERROR SAVING GAME <<<<" + e.getMessage());
                        }
                        continue;
                    } else if (pilihanTarget == 6) {
                        try (ObjectInputStream ois = new ObjectInputStream(
                            new FileInputStream("savegame_rpg.dat"))) {

                            monsterWave = (ArrayList<enemy>) ois.readObject();
                            System.out.println(">>>> GAME LOADED! <<<<");
                        } catch (FileNotFoundException e) {
                            System.out.println(">>>> NO SAVE FILE FOUND <<<<" + e.getMessage());
                        } catch (IOException | ClassNotFoundException e) {
                            System.out.println(">>>> ERROR: Error occured while  <<<<" + e.getMessage());
                        }
                        continue;
                    }

                if (pilihanTarget < 1 || pilihanTarget > monsterWave.size()) {

                    System.out.println(
                    "Invalid choice! You lose your turn.");

                    continue;
                }

                int indexMonster = pilihanTarget - 1;
                enemy target = monsterWave.get(indexMonster);

                System.out.println(
                "Enter your attack power (10-100): ");

                int power = input.nextInt();

                if (power < 10 || power > 100) {

                    throw new invalidattack("Attack power must between 10-100!");
                }

                System.out.println("\n>>> YOUR ATTACK RESULT <<<");

                target.takeDamage(power);

                if (target.healthPoint <= 0) {

                    System.out.println(target.enemyName + " has been shattered into dust");

                    if (target instanceof canloot) {

                        canloot monsterLoot =
                        (canloot) target;

                        monsterLoot.dropItem();
                    }

                    monsterWave.remove(indexMonster);
                }

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                "ERROR INPUT: You must enter a number!");

                input.nextLine();
                continue;
            } 

            if (monsterWave.isEmpty()) {
                System.out.println("\nCONGRATULATIONS! All monsters have been defeated.");
            }

            System.out.println("\n MONSTER'S TURN");

            for (int i = 0; i < monsterWave.size(); i++) {

                enemy activeMonster = monsterWave.get(i);

                if (activeMonster.healthPoint <= 0) {

                    System.out.println(activeMonster.enemyName
                    + " has been slain. It cannot attack.");

                    continue;
                } 

                activeMonster.suaraKhas();

                if (activeMonster instanceof canfly) {

                    System.out.println(
                    "[WARNING! AIR ATTACK DETECTED]");

                    canfly flyingMonster =
                    (canfly) activeMonster;

                    flyingMonster.takeOff();
                    flyingMonster.airAttack();

                } else {

                    activeMonster.attackPlayer();
                }
            }

            System.out.println(
            "-----------------------------------------------------");

            boolean allDied = true;

            for (int i = 0; i < monsterWave.size(); i++) {

                if (monsterWave.get(i).healthPoint > 0) {

                    allDied = false;
                    break;
                }
            }

            if (allDied) {
                System.out.println(
                "\nCONGRATULATIONS! You've defeated this monster wave.");

                isPlaying = false;
            }

            
        }

    input.close();
    }
       
}



