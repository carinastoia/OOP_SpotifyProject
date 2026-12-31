package spotify.service;
import spotify.model.Song;
import java.util.ArrayList;
import java.util.List;
public class RecommendationService {

   public List<Song> recommendedByGenre(List<Song> songs, String genre)
   {
     List<Song> recommendations=new ArrayList<>();

     if (songs==null || genre==null || genre.isBlank())
         return recommendations;

     for (Song song:songs)
     {
         if (song != null && song.getGenre().equalsIgnoreCase(genre))
             recommendations.add(song);
     }
         return recommendations;

   }

    public List<Song> recommendedByArtist(List<Song> songs, String artistName)
    {
        List<Song> recommendations=new ArrayList<>();

        if (songs==null || artistName==null || artistName.isBlank())
            return recommendations;

        for (Song song:songs)
        {
            if (song != null && song.getArtist().getName().equalsIgnoreCase(artistName))
                recommendations.add(song);
        }
        return recommendations;

    }

}
