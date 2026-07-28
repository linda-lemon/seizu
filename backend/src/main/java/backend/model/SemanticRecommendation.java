package backend.model;

public class SemanticRecommendation {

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