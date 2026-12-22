public class Main {
    public static void main(String[] args) {
        Artist invalidArtist = new Artist("   ", null, 1850);
        Song invalidSong = new Song("", null, -20);
        System.out.println("Invalid artist -> " + invalidArtist);
        System.out.println("Invalid song   -> " + invalidSong);
        System.out.println();

        Artist nbhd = new Artist("The Neighbourhood", "alternative", 2011);
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        System.out.println("Artists: " + nbhd + " | " + aru);

        Song reflections = new Song("Reflections", nbhd, 244);
        Song sweaterWeather = new Song("Sweater Weather", nbhd, 240);
        Song mySong = new Song("Bibinur", aru, 200);
        Song starlight = new Song("Starlight", aru, 185);

        Playlist favorites = new Playlist("Favorites", 6);
        favorites.add(reflections);
        favorites.add(mySong);
        favorites.add(starlight);

        Playlist lateNight = new Playlist("Late Night", 4);
        lateNight.add(reflections);
        lateNight.add(sweaterWeather);

        favorites.playAll();
        favorites.playAll();
        favorites.playAll();
        lateNight.playAll();

        reflections.like();
        reflections.like();
        reflections.like();
        mySong.like();
        mySong.like();
        sweaterWeather.like();

        System.out.println();
        favorites.printReport();
        lateNight.printReport();

        System.out.println();
        System.out.println("Shared song plays -> in Favorites: " + favorites.get(0).getPlays()
                + ", in Late Night: " + lateNight.get(0).getPlays()
                + " (same object: " + (favorites.get(0) == lateNight.get(0)) + ")");

        System.out.println("Most played in Favorites: " + favorites.mostPlayed());
        favorites.moveUp(2);
        Song removed = favorites.remove(2);
        System.out.println("After moveUp(2) and remove(2) [removed: " + removed.getTitle() + "]:");
        favorites.printReport();

        System.out.println();
        Song[] copy = favorites.getSongs();
        copy[0] = null;
        System.out.println("getSongs() copy check -> copy[0] = " + copy[0]
                + ", playlist get(0) = " + favorites.get(0).getTitle());
    }
}
