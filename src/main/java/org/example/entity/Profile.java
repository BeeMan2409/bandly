package org.example.entity;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Inheritance(strategy = InheritanceType.JOINED) // или SINGLE_TABLE
@Table(name = "profiles")
public abstract class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, unique = true)
    protected UUID id;

    @Column(name = "owner", length = 64, nullable = false)
    protected String owner;

    @Column(name = "name", length = 32, nullable = false)
    protected String name;

    @Column(name = "description", length = 256, nullable = true)
    protected String description;

    @Column(name = "instrument", nullable = true)
    protected Instrument instrument;

    @Column(name = "genre", nullable = true)
    protected Genre genre;

    @ElementCollection
    private List<Instrument> instruments;

    @ElementCollection
    private List<Genre> genres;

    public UUID getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Instrument getInstrument() {
        return instrument;
    }

    public void setInstrument(Instrument instrument) {
        this.instrument = instrument;
    }

    public Profile(){}

}
