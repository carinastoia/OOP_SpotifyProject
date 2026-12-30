package spotify.model;

import java.time.LocalDate;

public abstract class MediaItem {
    private String title;
    private LocalDate releaseDate;
    private int id;
    private Artist artist;

    public MediaItem(String title, LocalDate releaseDate, int id, Artist artist)
    {
        if(title==null || title.isBlank())
        {
            throw new IllegalArgumentException("Invalid title");
        }
        this.title=title;
        if(releaseDate==null || releaseDate.isAfter(LocalDate.now()))
        {
            throw new IllegalArgumentException("Invalid release date");
        }
        this.releaseDate=releaseDate;
        if(id <= 0)
        {
            throw new IllegalArgumentException("Invalid ID");
        }
        this.id=id;
        if(artist==null)
        {
            throw new IllegalArgumentException("Invalid artist");
        }
        this.artist=artist;
    }

    public String getTitle()
    {
        return title;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public int getId() {
        return id;
    }

    public Artist getArtist() {
        return artist;
    }
}
