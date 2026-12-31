package spotify.service;

import spotify.model.Song;

import java.util.ArrayList;
import java.util.List;

public class MusicLibrary {

    private List<Song> songs=new ArrayList<>();

    public void addSong(Song song)
    {
        if (song==null ) throw new IllegalArgumentException("Melodia nu poate fi null.");
        for (Song s:songs)
        {
            if (s.getId()==song.getId()) throw new IllegalArgumentException("Melodia nu poate fi adaugaa deoarece exista alta melodie cu acelasi ID.");
        }
        songs.add(song);
    }


    public List<Song> getAllSongs()
    {   return new ArrayList<>(songs);
    }

    public boolean  deleteSong(int id)
    {
     return songs.removeIf(song->song.getId()==id);
    }

    public List<Song> findSongByTitle(String title)
    {
        List<Song> found=new ArrayList<>();

        if (title==null || title.isBlank())
        return found;

        for (Song song : songs)
        {
            if (song.getTitle().toLowerCase().contains(title.toLowerCase() ))
                found.add(song);
        }
        return found;
    }

    public List<Song> findSongByArtist(String name)
    {
        List<Song> found=new ArrayList<>();

        if (name==null || name.isBlank())
            return found;

        for (Song song : songs)
        {
            if (song.getArtist().getName().toLowerCase().contains(name.toLowerCase() ))
                found.add(song);
        }
        return found;
    }


}


