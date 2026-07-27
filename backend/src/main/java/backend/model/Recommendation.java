package backend.model;

import java.util.List;

public class Recommendation {

    private MangaDetails manga;

    private double score;

    private List<Author> sharedAuthors;

    private List<Genre> sharedGenres;

    private List<Theme> sharedThemes;

    private List<Demographic> sharedDemographics;

    private List<Serialisation> sharedSerialisation;

    public Recommendation(MangaDetails manga, double score, List<Author> sharedAuthors,
                          List<Genre> sharedGenres, List<Theme> sharedThemes, List<Demographic> sharedDemographics,
                          List<Serialisation> sharedSerialisation) {
        this.manga = manga;
        this.score = score;
        this.sharedAuthors = sharedAuthors;
        this.sharedGenres = sharedGenres;
        this.sharedThemes = sharedThemes;
        this.sharedDemographics = sharedDemographics;
        this.sharedSerialisation = sharedSerialisation;
    }

    public MangaDetails getManga() {
        return manga;
    }

    public double getScore() {
        return score;
    }

    public List<Author> getSharedAuthors() {
        return sharedAuthors;
    }

    public List<Genre> getSharedGenres() {
        return sharedGenres;
    }

    public List<Theme> getSharedThemes() {
        return sharedThemes;
    }

    public List<Demographic> getSharedDemographics() {
        return sharedDemographics;
    }

    public List<Serialisation> getSharedSerialisation() {
        return sharedSerialisation;
    }
}