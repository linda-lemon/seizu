package backend.service;

import backend.mapper.MangaMapper;
import backend.model.MangaDetails;
import backend.model.SemanticRecommendation;
import backend.util.SimilarityCalculator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;


@Service
public class SemanticRecommendationService {

    private final EmbeddingLoaderService embeddingLoader;
    private final MangaMapper mangaMapper;

    public SemanticRecommendationService(EmbeddingLoaderService embeddingLoader, MangaMapper mangaMapper) {
        this.embeddingLoader = embeddingLoader;
        this.mangaMapper = mangaMapper;
    }

    public List<SemanticRecommendation> getSemanticRecommendations(int mangaId) {

        Map<Integer, List<Double>> embeddings = embeddingLoader.getEmbeddings(); // load embeddings

        List<Double> sourceEmbedding = embeddings.get(mangaId); // get list of mangaIds


        // null check for embeddings
        if (sourceEmbedding == null) {
            return new ArrayList<>();
        }

        List<SemanticRecommendation> results =
                new ArrayList<>();


        for (Integer otherId : embeddings.keySet()) {

            if (otherId.equals(mangaId))
                continue;


            double similarity =
                    SimilarityCalculator.cosineSimilarity(
                            sourceEmbedding,
                            embeddings.get(otherId)
                    );

            MangaDetails manga = mangaMapper.getMangaDetailsById(otherId);

            results.add(
                    new SemanticRecommendation(
                            manga, // pass in entire manga object into SemanticRecommendation
                            similarity
                    )
            );

            results.sort(
                    Comparator.comparing( // what is a comparator lol??
                            SemanticRecommendation::getScore // what is this syntax?
                    ).reversed()
            );

        }
        return results.subList(0, 9);
    }
}

