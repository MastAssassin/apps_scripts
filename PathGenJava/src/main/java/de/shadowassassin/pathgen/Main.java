package de.shadowassassin.pathgen;

import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main() {

    Inventory inventory = new Inventory();
    System.out.println("Wenn mir jemals langweilig werden sollte baue ich vllt eine grafische Oberflaeche.");
    boolean changed = false;
    boolean end = false;
    while (!end)
        {
            String menu = "Funktionen: \n"
                        + "Pfad generieren               : " +"gen\n"
                        + "Blockbibliothek erweitern     : " + "add\n"
                        + "Blockbibliothek verkleinern   : " + "del\n"
                        + "Blockbibliothek zuruecksetzen : " + "res\n"
                        + "Blockbibliothek ausgeben      : " + "ls\n"
                        + "Prgramm beenden               : " + "end\n"
                        + "Waehle Funktion: ";
            System.out.print(menu);
            String input = sc.nextLine().trim();

            switch (input){
            case "gen":{
                generatePath(inventory);
                break;
            }
            case "add":{
                System.out.print("Neuer Block, Name: ");
                String name = sc.next().trim();
                System.out.print("Neuer Block, Kuerzel: ");
                char k = sc.next().trim().toLowerCase().charAt(0);
                inventory.addBlock(new Block(name, k));
                changed = true;
                break;
            }
            case "del":{
                inventory.deleteBlock();
                changed = true;
                break;
            }
            case "res":{
                inventory.setDefault();
                changed = true;
                break;
            }
            case "ls":{
                inventory.listItems();
                break;
            }
            case "end":{
                end = true;
                break;
            }
            default:{
                    System.out.println("Fehler: falsche Eingabe!");
            }
            }
        }
        if (changed) inventory.writeFile();
        System.exit(0);
    }

    static void generatePath(Inventory inv)
    {
        int lenght, width;
        try{
        System.out.print("Laenge des Pfades: ");
        String rawL = sc.nextLine().trim();
        System.out.print("Breite des Pfades: ");
        String rawW = sc.nextLine().trim();
        lenght = Integer.parseInt(rawL);
        width = Integer.parseInt(rawW);
        } catch (NumberFormatException e){
            System.err.println("Fehler: " + e.getMessage());
            return;
            }
        for (int i = 0; i < lenght; i++)
            {
            for (int j = 0; j < width; j++)
                {
                    Random rand = new Random();
                    int rng = rand.nextInt(inv.getList().size());
                    System.out.printf("[%c] ", inv.getList().get(rng).getKuerzel());
                }
            System.out.print("\n\n");
            }
    }
}
