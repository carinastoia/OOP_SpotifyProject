package spotify.model;

import java.time.LocalDate;

public class Artist {
    private String name;
    private LocalDate birthDate;
    private String[] genre;
    private String country;

    public Artist(String name, LocalDate birthDate, String[] genre, String country )
    {
        if(name==null || name.isBlank())
        {
            throw new IllegalArgumentException("Invalid artist name");
        }
        this.name=name;
        if(birthDate==null || birthDate.isAfter(LocalDate.now()))
        {
            throw new IllegalArgumentException("Invalid birth date");
        }
        this.birthDate=birthDate;
        if(genre==null || genre.length==0) {
            throw new IllegalArgumentException("Invalid genre format");
        }
        for(String g:genre)
            if(g==null || g.isBlank())
            {
                throw new IllegalArgumentException("Invalid genre");
            }
        this.genre=genre.clone();
        if(country==null || country.isBlank())
        {
            throw new IllegalArgumentException("Invalid country");
        }
        this.country=country;
    }

    public String getName()
    {
        return name;
    }

    public LocalDate getBirthDate()
    {
        return birthDate;
    }

    public String getCountry()
    {
        return country;
    }

    public String[] getGenre()
    {
        return genre.clone();
    }

    @Override
    public String toString()
    {
        return this.name+" | "+this.birthDate+" | "+String.join(", ", genre)+" | "+this.country;
    }
}
