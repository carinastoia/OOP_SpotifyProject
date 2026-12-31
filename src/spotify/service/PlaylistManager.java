package spotify.service;

import spotify.model.Playlist;

import java.util.Iterator;
import java.util.List;

import java.util.ArrayList;

public class PlaylistManager {

    private List<Playlist> playlists=new ArrayList<>();


    public Playlist createPlaylist(String name)
    {
        Playlist playlist=new Playlist(name);
         playlists.add(playlist);
         return playlist;
    }


    public List<Playlist> getPlaylists()
    {
        return new ArrayList<Playlist>(playlists);
    }


    public List<Playlist> findPlaylistByName(String name)
    {
        List<Playlist> results=new ArrayList<>();

        if(name==null || name.isBlank())
            return results;

        for (Playlist playlist:playlists)
        {
            String title=playlist.getName().toLowerCase();

            String search=name.toLowerCase();

            if(title.contains(search))
                results.add(playlist);
        }
        return results;
    }

    public int deletePlaylist(String name)
    {//return cate playlisturi au fost sterse, daca exista doua cu acelasi nume se sterg ambele
        if(name==null || name.isBlank())
            return 0;

        int deleted=0;
        Iterator<Playlist> iterator=playlists.iterator();
        while (iterator.hasNext())
        {   Playlist playlist=iterator.next();
            if (playlist.getName().equalsIgnoreCase(name))
            {
                iterator.remove();
                deleted++;
            }
        }
        return deleted;
    }


}
