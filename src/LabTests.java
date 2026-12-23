public class LabTests {
    static int passed = 0;
    static int failed = 0;

    static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("Normal: Artist active after debut", a.isActiveIn(2020));

        Song s = new Song("Track", a, 185);
        s.play();
        check("Normal: duration formatting 185 -> 3:05", s.duration().equals("3:05"));
        check("Normal: like succeeds after play", s.like() && s.getLikes() == 1);

        Playlist p = new Playlist("Mix", 3);
        p.add(s);
        check("Normal: likeRate is double 1.0", Math.abs(s.likeRate() - 1.0) < 0.0001);

        // Boundary cases
        Artist aMin = new Artist("Old", "jazz", 1900);
        check("Boundary: debutYear 1900 allowed", aMin.getDebutYear() == 1900);

        Artist aMax = new Artist("New", "rock", 2026);
        check("Boundary: debutYear 2026 active in 2026", aMax.isActiveIn(2026));

        Playlist pSmall = new Playlist("Tiny", 0);
        check("Boundary: capacity < 1 becomes 1", pSmall.getCapacity() == 1);

        Playlist pBig = new Playlist("Huge", 500);
        check("Boundary: capacity > 100 becomes 100", pBig.getCapacity() == 100);

        // Invalid cases
        Artist badA = new Artist("  ", null, 1899);
        check("Invalid: blank artist name -> Unknown artist",
                badA.getName().equals("Unknown artist") && badA.getDebutYear() == 0);

        Song badS = new Song(null, null, 0);
        check("Invalid: unknown song duration -> -:--", badS.duration().equals("-:--"));
        check("Invalid: like without play returns false", !badS.like());
        check("Invalid: duplicate add returns false", !p.add(s));
        check("Invalid: remove bad index returns null", p.remove(-1) == null);

        // Copy check
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("Copy check: modifying getSongs() does not affect playlist", p.get(0) == s);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}