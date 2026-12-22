public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases (4)
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("artist stores valid fields and formats toString",
                aru.getName().equals("Aru Nova") && aru.getGenre().equals("pop")
                        && aru.getDebutYear() == 2018 && aru.isActiveIn(2024)
                        && !aru.isActiveIn(2015) && aru.toString().equals("Aru Nova (pop, since 2018)"));

        Song s1 = new Song("Bibinur", aru, 185);
        s1.play();
        s1.play();
        boolean liked = s1.like();
        check("song play, like, double likeRate and duration",
                liked && s1.getPlays() == 2 && s1.getLikes() == 1
                        && s1.likeRate() == 0.5 && s1.duration().equals("3:05"));

        Song s2 = new Song("Starlight", aru, 200);
        Song s3 = new Song("Night Drive", aru, 215);
        Playlist list = new Playlist("Mix", 5);
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.playAll();
        s2.play();
        s2.play();
        s2.play();
        check("playlist add, playAll, totalSeconds and mostPlayed",
                list.getCount() == 3 && list.totalSeconds() == 600 && list.mostPlayed() == s2);

        boolean moved = list.moveUp(2);
        Song removed = list.remove(0);
        check("playlist moveUp swaps and remove shifts without gaps",
                moved && removed == s1 && list.getCount() == 2
                        && list.get(0) == s3 && list.get(1) == s2 && list.get(2) == null);

        // Boundary cases (4)
        Artist a1900 = new Artist("Early", "jazz", 1900);
        Artist a2026 = new Artist("Fresh", "indie", 2026);
        check("artist debutYear boundaries 1900 and 2026",
                a1900.getDebutYear() == 1900 && a1900.isActiveIn(1900) && !a1900.isActiveIn(1899)
                        && a2026.getDebutYear() == 2026 && a2026.isActiveIn(2026));

        Song sMin = new Song("Short", aru, 1);
        Song sMax = new Song("Hour", aru, 3600);
        check("song seconds boundaries 1 and 3600 and zero-play likeRate",
                sMin.duration().equals("0:01") && sMin.likeRate() == 0.0
                        && sMax.duration().equals("60:00"));

        Playlist pMin = new Playlist("Tiny", 0);
        Playlist pMax = new Playlist("Huge", 150);
        check("playlist capacity clamped to 1..100 and rejects when full",
                pMin.getCapacity() == 1 && pMax.getCapacity() == 100
                        && pMin.add(sMin) && !pMin.add(sMax));

        Playlist empty = new Playlist("Empty", 3);
        Playlist tieList = new Playlist("Ties", 3);
        Song t1 = new Song("First", aru, 100);
        Song t2 = new Song("Second", aru, 100);
        t1.play();
        t2.play();
        tieList.add(t1);
        tieList.add(t2);
        check("mostPlayed tie returns first, empty returns null, moveUp bounds",
                empty.mostPlayed() == null && tieList.mostPlayed() == t1
                        && !tieList.moveUp(0) && !tieList.moveUp(tieList.getCount()));

        // Invalid cases (3)
        Artist badArtist = new Artist("   ", null, 1899);
        Artist futureArtist = new Artist(null, "  ", 2027);
        check("invalid artist values stored as unknown",
                badArtist.getName().equals("Unknown artist") && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0 && !badArtist.isActiveIn(2026)
                        && !badArtist.isActiveIn(0) && badArtist.toString().equals("Unknown artist (other)")
                        && futureArtist.getDebutYear() == 0);

        Song badSong = new Song("  ", null, 0);
        Song overHour = new Song(null, null, 3601);
        boolean likeBeforePlay = badSong.like();
        badSong.play();
        boolean firstLike = badSong.like();
        boolean secondLikeSamePlay = badSong.like();
        check("invalid song values stored as unknown and extra like rejected",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0 && badSong.duration().equals("-:--")
                        && overHour.getSeconds() == 0
                        && !likeBeforePlay && firstLike && !secondLikeSamePlay && badSong.getLikes() == 1);

        Playlist badPlaylist = new Playlist("   ", -10);
        Song sameTitleDifferentObj = new Song("First", aru, 100);
        check("invalid playlist name, null or duplicate add, and bad indices",
                badPlaylist.getName().equals("New playlist")
                        && !tieList.add(null) && !tieList.add(t1) && tieList.add(sameTitleDifferentObj)
                        && tieList.get(-1) == null && tieList.get(tieList.getCount()) == null
                        && tieList.remove(-1) == null && tieList.remove(tieList.getCount()) == null);

        // Copy check (1)
        Song[] copy = list.getSongs();
        Song originalFirst = list.get(0);
        copy[0] = null;
        check("getSongs returns a new copy array of length count",
                copy.length == list.getCount() && list.get(0) == originalFirst && list.getSongs() != copy);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
