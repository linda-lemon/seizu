package backend.model;

public class MangaEmbedding {

    private int mangaId;

    private String embedding;


    public int getMangaId() {
        return mangaId;
    }


    public void setMangaId(int mangaId) {
        this.mangaId = mangaId;
    }


    public String getEmbedding() {
        return embedding;
    }


    public void setEmbedding(String embedding) {
        this.embedding = embedding;
    }
}