public class Artwork {
    int year;
    String name;
    String artist;

        public Artwork (String name, String artist, int year){
            this.year = year;
            this.name = name;
            this.artist = artist;
        }
    public static void main(String[] args) {
        Artwork monaLisa = new Artwork("Mona Lisa", "Leonardo da Vinci", 1503);
        System.out.println("The " + monaLisa.name + " was painted by " + monaLisa.artist + " in " + monaLisa.year + ".");
        Artwork raft = new Artwork("The Raft of Medusa", "Théodore Géricault", 1818);
        System.out.println("This work is called " + raft.name + ".");
        System.out.println(raft.name + " was created by " + raft.artist + " in " + raft.year + "."); 
    }
}
