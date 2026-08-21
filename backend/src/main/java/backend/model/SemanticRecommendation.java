package backend.model;

import java.io.Serializable;

public class SemanticRecommendation implements Serializable {

    private MangaDetails manga;

    private double score;

    public SemanticRecommendation(
            MangaDetails manga,
            double score
    ) {
        this.manga = manga;
        this.score = score;
    }


    public MangaDetails getManga() {
        return manga;
    }


    public double getScore() {
        return score;
    }
}