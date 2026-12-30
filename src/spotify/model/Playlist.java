package spotify.model;
import java.util.ArrayList;
import java.util.List;
import spotify.exception.InvalidPlaylistException;

public class Playlist {

    private String name;
    private List<Song> songs= new ArrayList<>();

    public Playlist(String name)
    {  // verifica numele cand creez playlistul prima data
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

    public void addSong(Song song)
    {
        if (song==null)
        {
            throw new InvalidPlaylistException("Melodia nu poate fi null.");

        }
        songs.add(song);
    }

    public List<Song> getSongs()
    {
        return new ArrayList<>(songs);
    }

    public void removeSong(Song song)
    {
        if (song==null)
            throw new InvalidPlaylistException("Melodia nu poate fi null.");
       if (!songs.contains(song))
           throw new InvalidPlaylistException("Melodia nu se afla in playlist-ul "+this.name+".");
       songs.remove(song);
    }

    public int getSongCount() //cate melodi are playlistul
    {
        return songs.size();
    }

    public int getTotalDuration()
    {
        int s=0;
        for(Song song: songs)
        {
            s+=song.getDuration();
        }
        return s;
    }

    public List<Song> findSongByTitleOrArtist(String searched)
    {
        List<Song> results=new ArrayList<>();

        if(searched==null || searched.isBlank())
            return results;

      for (Song song:songs)
      {
          String title=song.getTitle().toLowerCase();
          String artistName=song.getArtist().getName().toLowerCase();
          String search=searched.toLowerCase();

          if(title.contains(search) || artistName.contains(search))
              results.add(song);
      }
      return results;
    }



}
