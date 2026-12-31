package spotify.model;

import java.time.LocalDateTime;

public class ListeningRecord {

    private Song song;
    private LocalDateTime listenedAt;

    public ListeningRecord(Song song, LocalDateTime listenedAt)
    {  if (song==null)
        throw new  IllegalArgumentException("Melodia nu poate fi null.");
        if ( listenedAt==null ||listenedAt.isAfter(LocalDateTime.now()) )
            throw new  IllegalArgumentException("Data si ora nu sunt valide.");

      this.song=song;
      this.listenedAt=listenedAt;
    }

public Song getSong()
{
    return song;
}

public LocalDateTime getListenedAt()
{
    return listenedAt;
}


}
