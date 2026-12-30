package spotify.model;

import java.time.LocalDate;

public class Song extends MediaItem {
    private int duration;
    private String genre;

    public Song(String title, LocalDate releaseDate, int id, Artist artist, int duration, String genre)
    {
        super(title, releaseDate, id, artist);
        if(duration <= 0)
        {
            throw new IllegalArgumentException("Invalid duration");
        }
        this.duration=duration;
        if(genre==null || genre.isBlank()) {
        throw new IllegalArgumentException("Invalid song genre format");
    }
        this.genre=genre;
    }

    public int getDuration(){
        return duration;
    }

    public String getGenre() {
        return genre;
    }
}
