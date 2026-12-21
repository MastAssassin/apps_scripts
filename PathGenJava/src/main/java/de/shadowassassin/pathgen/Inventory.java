package de.shadowassassin.pathgen;

import java.util.*;
import java.io.*;
import java.nio.file.*;
import com.google.gson.*;

public class Inventory {
    Scanner sc = new Scanner(System.in);
    static final Path F_INVENTORY = Path.of("inventory.json");
    private List<Block> blocklist = new ArrayList<>();

    public Inventory() {
    try{
        if(Files.notExists(F_INVENTORY)|| Files.size(F_INVENTORY)==0){
            System.out.println("inventory.json nicht gefunden oder leer. Lege neue Standard-Blockliste an.");
            setDefault();
            writeFile();
            return;
        }
        } catch (IOException e){
            System.err.println("Fehler: "+ e.getMessage());
            return;
            }
    System.out.println("inventory.json gefunden! Lese...");
    try{
        blocklist.clear();
        String json = Files.readString(F_INVENTORY);
        JsonArray arr = JsonParser.parseString(json).getAsJsonArray();
        for (JsonElement elem : arr){
            JsonObject j = elem.getAsJsonObject();
            if (!j.has("name")|| !j.has("kuerzel")){
            System.out.println("Unvollstaendiges JSON-Objekt, uespringe...");
            continue;
            }
            addBlock(new Block (j.get("name").getAsString(), j.get("kuerzel").getAsString().charAt(0)));
        }
        System.out.println("inventory.json erfolgreich gelesen!");
    }catch (IOException e){
       System.err.println("Fehler: " + e.getMessage()); }
     catch(JsonParseException e){
        System.err.println("Fehler: " + e.getMessage());}
    }

    void listItems() {
        System.out.println(this);
    }

    List<Block> getList(){return blocklist;}

    void setDefault() {
        blocklist.clear();
        String[] sarr = { "stone", "stonebrick", "cobblestone", "(chiseled)_dirt", "andesite" };
        char[] carr = { 's', 'b', 'c', 'd', 'a' };
        for (int i = 0; i < 5; i++) {
            addBlock(new Block(sarr[i], carr[i]));
        }

    }

    void addBlock(Block block) {
        for (int i = 0; i < (blocklist.size() - 1); i++) {
            if ((blocklist.get(i + 1).getId() - blocklist.get(i).getId()) > 1) {
                block.setId(++i);
                blocklist.add(i, block);
                return;
            }
        }
        block.setId((blocklist.size()));
        blocklist.add(block);
    }

    void deleteBlock() {
        listItems();
        System.out.print("Name, ID oder Kuerzel: ");
        String input = sc.next();
        boolean isNum = input.matches("\\d");
        if (isNum) {
            int id = Integer.parseInt(input);
            for (int i = 0; i < blocklist.size(); i++) {
                if (blocklist.get(i).getId() == id) {
                    blocklist.remove(i);
                    for (int j = i; j < blocklist.size(); j++) {
                        blocklist.get(j).setId(j);
                    }
                    System.out.println("Block geloescht");
                    return;
                }
            }
        }

        if (input.length() == 1) {
            char c = input.charAt(0);
            for (int i = 0; i < blocklist.size(); i++) {
                if (blocklist.get(i).getKuerzel() == c) {
                    blocklist.remove(i);
                    for (int j = i; j < blocklist.size(); j++) {
                        blocklist.get(j).setId(j);
                    }
                    System.out.println("Block geloescht");
                    return;
                }
            }
        }
        for (int i = 0; i < blocklist.size(); i++) {
            if (blocklist.get(i).getName().equals(input)) {
                blocklist.remove(i);
                for (int j = i; j < blocklist.size(); j++) {
                    blocklist.get(j).setId(j);
                }
                System.out.println("Block geloescht");
                return;
            }
        }
        System.out.println("Block nicht gefunden!");
    }

    void writeFile() {
        JsonArray arr = parseList();
        try {
            Files.writeString(F_INVENTORY, arr.toString());
            System.out.println("inventory.json erfolgreich geschrieben!");
        } catch (IOException e) {
            System.err.println("Fehler: " + e.getMessage());
        }
    }

    private JsonArray parseList() {
        JsonArray arr = new JsonArray();
        for (int i = 0; i < blocklist.size(); i++) {
            Block block = blocklist.get(i);
            JsonObject j = new JsonObject();
            j.addProperty("name", block.getName());
            j.addProperty("kuerzel", block.getKuerzel());
            arr.add(j);
        }
        return arr;
    }

    @Override
    public String toString() {
        if (blocklist.size() == 0)
            return "Fehler: Liste ist leer!";
        String out = "Anzahl gespeicherte Bloecke: " + blocklist.size() + '\n'
                + "--------------------------------" + '\n'
                + "Block ID" + " || " + "      Blockname      " + " || " + "Kuerzel" + '\n'
                + "--------------------------------------------" + '\n';
        for (Block block : blocklist) {
            out = out + block.toString() + '\n';
        }
        return out;
    }
}
