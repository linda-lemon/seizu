package backend.model;

public record Manga(
        int mangaId,
        String title,
        String titleEnglish,
        String titleJapanese,
        String startDate,
        String endDate,
        String type,
        double score,
        int scoredBy,
        String status,
        int chapters,
        int volumes,
        String synopsis,
        String background,
        String mainPicture
) {
}