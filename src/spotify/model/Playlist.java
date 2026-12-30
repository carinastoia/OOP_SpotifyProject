package spotify.model;

import spotify.exception.InvalidPlaylistException;

public class Playlist {

    private String name;

    public Playlist(String name)
    {  // verifica numele cand creez playlistul pprima data
        if (name==null || name.isBlank())
        {
            throw new InvalidPlaylistException("Numele playlistului nu poate fi gol.");
        }
        this.name=name;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {  //verfica numele cand vreau sa l schimb ulterior
        if (name==null || name.isBlank())
        {
            throw new InvalidPlaylistException("Numele playlistului nu poate fi gol.");
        }
        this.name=name;
    }
}
