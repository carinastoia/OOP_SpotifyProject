package spotify.service;

import spotify.model.Song;

public class MusicPlayer {

    private Song currentSong;
    private boolean playing;
    private boolean paused;

    public void play(Song song)
    {
        if (song==null)
            throw new IllegalArgumentException("Melodia nu poate fi null.");

        currentSong=song;
        playing=true;
        paused=false;
    }

    public void pause()
    {
        if (playing)
        {
            playing=false;
            paused=true;
        }
    }

    public void resume()
    {
        if (paused&&currentSong!=null)
        {
            playing=true; paused=false;
        }
    }

    public void stop()
    {
        playing=false;
        paused=false;
        currentSong=null;
    }

    public Song getCurrentSong()
    {
        return currentSong;
    }


    public boolean isPlaying()
    {
        return playing;
    }

}