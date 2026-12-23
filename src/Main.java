public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Steppe Pulse", "indie", 2021);

        Song s1 = new Song("Night Almaty", a1, 185);
        Song s2 = new Song("Skyline", a1, 210);
        Song s3 = new Song("Tolganay", a2, 160);
        Song s4 = new Song("Echo", a2, 240);

        Artist badArtist = new Artist("   ", null, 1800);
        Song badSong = new Song("", null, -50);
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Invalid song: " + badSong);
        System.out.println();

        Playlist p1 = new Playlist("Morning Drive", 5);
        Playlist p2 = new Playlist("Favorites", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s3.like();

        System.out.println("=== Reports ===");
        p1.printReport();
        System.out.println();
        p2.printReport();

        System.out.println("\nShared song plays in p1: " + p1.get(0).getPlays());
        System.out.println("Shared song plays in p2: " + p2.get(0).getPlays());

        p1.moveUp(2);
        System.out.println("\nAfter moveUp(2) in p1:");
        p1.printReport();

        System.out.println("\nMost played in p1: " + p1.mostPlayed());

        Song removed = p1.remove(1);
        System.out.println("\nRemoved from p1: " + removed);
        p1.printReport();

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("\nAfter setting copy[0] = null:");
        System.out.println("p1.get(0) is still: " + p1.get(0));
    }
}