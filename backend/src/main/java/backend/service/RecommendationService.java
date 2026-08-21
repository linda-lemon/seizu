package backend.service;

import backend.mapper.MangaMapper;
import backend.model.*;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class RecommendationService {

    private final MangaMapper mapper;

    public RecommendationService(MangaMapper mapper) {
        this.mapper = mapper;
    }

    public List<Recommendation> getRecommendations(int id) {

        MangaDetails source = // the manga the user is currently viewing
                mapper.getMangaDetailsById(id);

        List<MangaDetails> all = // all manga in the database to compare with
                mapper.getAllMangaDetails();

        /*
        Although we're using a stream, the list is NOT dynamic. Streams just look more declarative/descriptive rather
        than a normal loop, can enable parallel processing (functional programming in Java! although dataset is too small here),
         and avoid temporary variables.
         */
        return all.stream()
                .filter(candidate -> candidate.getMangaId() != id) // only compare with manga which is not the source
                .map(candidate -> // convert each candidate to a recommendation object with its attached score
                        buildRecommendation(source, candidate) // as well as its matching genres, themes etc. for recommendation reason
                )
                .sorted((a, b) ->
                        Double.compare(b.getScore(), a.getScore())) //sort each recommendation object by its score. Which sorting algo?
                .limit(3) // keep only top 3
                .toList(); //

    }

    /*
    Build complete recommendation object by calculating shared attributes (genres, themes etc. for display later)
    then calling calculate score methods.
     */

    private Recommendation buildRecommendation(
            MangaDetails source,
            MangaDetails candidate
    ) {

        List<Genre> sharedGenres =
                source.getGenres().stream()
                        .filter(g ->
                                candidate.getGenres().stream()
                                        .anyMatch(c ->
                                                c.genreId() == g.genreId()
                                        )
                        )
                        .toList();


        List<Theme> sharedThemes =
                source.getThemes().stream()
                        .filter(t ->
                                candidate.getThemes().stream()
                                        .anyMatch(c ->
                                                c.themeId() == t.themeId()
                                        )
                        )
                        .toList();


        List<Demographic> sharedDemographics =
                source.getDemographics().stream()
                        .filter(d ->
                                candidate.getDemographics().stream()
                                        .anyMatch(c ->
                                                c.demographicId() == d.demographicId()
                                        )
                        )
                        .toList();


        List<Author> sharedAuthors =
                source.getAuthors().stream()
                        .filter(a ->
                                candidate.getAuthors().stream()
                                        .anyMatch(c ->
                                                c.authorId() == a.authorId()
                                        )
                        )
                        .toList();


        List<Serialisation> sharedSerialisations =
                source.getSerialisations().stream()
                        .filter(s ->
                                candidate.getSerialisations().stream()
                                        .anyMatch(c ->
                                                c.serialisationId() == s.serialisationId()
                                        )
                        )
                        .toList();


        double score = calculateScore(
                source,
                candidate
        );


        return new Recommendation(
                candidate,
                score,
                sharedAuthors,
                sharedGenres,
                sharedThemes,
                sharedDemographics,
                sharedSerialisations
        );

    }

    // --- Scoring system methods ---

    public double calculateScore(
            MangaDetails source,
            MangaDetails candidate
    ) {

        // Score is calculated sequentially, first comparing genre, then theme etc. Then adding all percentages together

        double genreScore = // create HashSets for every manga comparison
                calculateSimilarity(
                        getGenreIds(source.getGenres()), // get list of genres IDs and pass into compareGenres method
                        getGenreIds(candidate.getGenres())
                ) * 35;


        double themeScore =
                calculateSimilarity(
                        getThemeIds(source.getThemes()),
                        getThemeIds(candidate.getThemes())
                ) * 25;


        double demographicScore =
                calculateSimilarity(
                        getDemographicIds(source.getDemographics()),
                        getDemographicIds(candidate.getDemographics())
                ) * 20;


        double authorScore =
                calculateSimilarity(
                        getAuthorIds(source.getAuthors()),
                        getAuthorIds(candidate.getAuthors())
                ) * 15;


        double serialisationScore =
                calculateSimilarity(
                        getSerialisationIds(source.getSerialisations()),
                        getSerialisationIds(candidate.getSerialisations())
                ) * 5;


        return genreScore // add all scores to make percentage
                + themeScore
                + demographicScore
                + authorScore
                + serialisationScore;
    }


    /**
     * Generic calculate similarity method.
     *
     * @param source    The set of metadata tag IDs from the source manga
     * @param candidate The set of metadata tag IDs from the candidate manga
     * @return calculated score
     */
    private double calculateSimilarity(
            Set<Integer> source,
            Set<Integer> candidate
    ) {

        if (source.isEmpty()) {
            return 0;
        }

        int matches = 0;

        for (Integer id : source) {

            if (candidate.contains(id)) {
                matches++;
            }

        }

        return (double) matches / source.size();
    }

    // --- ID extractors helper classes ---

    /*
    We store the genreIds as a set instead of a list because we're interested in whether an ID exists, not its order
    Makes lookups faster.
     */
    private Set<Integer> getGenreIds(List<Genre> genres) {

        Set<Integer> ids = new HashSet<>();

        for (Genre genre : genres) {
            ids.add(genre.genreId());
        }

        return ids;
    }

    private Set<Integer> getAuthorIds(List<Author> authors) {

        Set<Integer> ids = new HashSet<>();

        for (Author author : authors) {
            ids.add(author.authorId());
        }

        return ids;
    }

    private Set<Integer> getThemeIds(List<Theme> themes) {

        Set<Integer> ids = new HashSet<>();

        for (Theme theme : themes) {
            ids.add(theme.themeId());
        }

        return ids;
    }

    private Set<Integer> getDemographicIds(List<Demographic> demographics) {

        Set<Integer> ids = new HashSet<>();

        for (Demographic demographic : demographics) {
            ids.add(demographic.demographicId());
        }

        return ids;
    }

    private Set<Integer> getSerialisationIds(List<Serialisation> serialisations) {

        Set<Integer> ids = new HashSet<>();

        for (Serialisation serialisation : serialisations) {
            ids.add(serialisation.serialisationId());
        }

        return ids;
    }


}

