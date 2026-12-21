package de.shadowassassin.pathgen;

public class Block
{
    private int id;
    private String name;
    private char kurzel;

    public Block(String n, char c)
        {
            id=0;
            name = n;
            kurzel = c;
        }
    //gggrrr kein Operator Overloading, Java ist Arsch
    int getId() {return id;}
    char getKuerzel(){return kurzel;}
    String getName(){return name;}
    void setId(int id){this.id = id;}

    @Override
    public String toString()
    {
        String out = "";
        if (id < 10) {out = "       " + id + " || ";}
        if (id >= 10) {out = "      " + id + " || ";}
        int len = (21 - name.length())/2;
        int mod = (21- name.length())%2;
        if (len != 0)
        {
            out = out + " ".repeat(len) + name + " ".repeat(len);
            if (mod != 0) out = out + " ";
            out = out + " || " + kurzel;
        }else{
        out = out + name + " || " + kurzel;
        }
        return out;
    }
}
