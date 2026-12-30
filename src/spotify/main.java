package spotify;

import spotify.model.Artist;
import spotify.model.Song;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.time.LocalDate;

public class main {
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> {
            JFrame window =new JFrame("Spotify");

            JLabel message = new JLabel("Welcome to Spotify!", SwingConstants.CENTER);

            window.add(message);
            window.setSize(600, 400);
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });

        Artist artist= new Artist("Inna", LocalDate.of(1986, 10, 16), new String[]{"Pop"}, "Romania" );
        System.out.println(artist);

        Song song=new Song("Sun is Up", LocalDate.of(2010, 9,30), 1,artist,194);
        System.out.println(song.getTitle()+"|"+song.getDuration());
    }
}
