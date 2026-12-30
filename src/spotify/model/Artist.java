package spotify.model;

import java.time.LocalDate;

public class Artist {
    private String name;
    private LocalDate birthDate;
    private String[] genre;
    private String country;

    public Artist(String name, LocalDate birthDate, String[] genre, String country )
    {
        this.name=name;
        this.birthDate=birthDate;
        this.genre=genre;
        this.country=country;
    }
}
