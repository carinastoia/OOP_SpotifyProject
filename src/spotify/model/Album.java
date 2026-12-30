package spotify.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Album extends MediaItem {

    private List<Song> songList;

    public Album(String title, LocalDate releaseDate, int id, Artist artist, List<Song> songList)
    {
        super(title, releaseDate, id, artist);
        if(songList==null || songList.contains(null))
        {
            throw new IllegalArgumentException("Invalid song");
        }
        this.songList=new ArrayList<>(songList);
    }

    public List<Song> getSongList() {
        return new ArrayList<>(songList);
    }
}
