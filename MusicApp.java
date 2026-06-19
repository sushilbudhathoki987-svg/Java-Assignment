class Song {
    String title;
    String artist;

    Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    void play() {
        System.out.println("Playing " + title + " by " + artist);
    }
}

class PopSong extends Song {
    PopSong(String title, String artist) {
        super(title, artist);
    }

    @Override
    void play() {
        System.out.println("Playing pop hit: " + title + " by " + artist + " - turn it up!");
    }
}

class RockSong extends Song {
    RockSong(String title, String artist) {
        super(title, artist);
    }

    @Override
    void play() {
        System.out.println("Cranking up the rock anthem: " + title + " by " + artist);
    }
}

class JazzSong extends Song {
    JazzSong(String title, String artist) {
        super(title, artist);
    }

    @Override
    void play() {
        System.out.println("Smooth jazz vibes: " + title + " by " + artist);
    }
}

public class MusicApp {
    public static void main(String[] args) {
        Song[] playlist = {
            new PopSong("Sunset Drive", "Nova Lane"),
            new RockSong("Thunder Road Revival", "The Iron Wolves"),
            new JazzSong("Midnight in Blue", "Theo Marsh")
        };

        for (Song song : playlist) {
            song.play();
        }
    }
}
