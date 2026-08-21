package backend.service;

import backend.mapper.MangaMapper;
import backend.model.MangaDetails;
import backend.model.SemanticRecommendation;
import backend.util.SimilarityCalculator;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;


@Service
public class SemanticRecommendationService {

    private final EmbeddingLoaderService embeddingLoader;
    private final MangaMapper mangaMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    public SemanticRecommendationService(EmbeddingLoaderService embeddingLoader, MangaMapper mangaMapper,
                                         RedisTemplate<String, Object> redisTemplate) {
        this.embeddingLoader = embeddingLoader;
        this.mangaMapper = mangaMapper;
        this.redisTemplate = redisTemplate;
    }

    public List<SemanticRecommendation> getSemanticRecommendations(int mangaId) {

        String key = "semantic:" + mangaId; // Redis cache key

        @SuppressWarnings("unchecked")
        List<SemanticRecommendation> cached = (List<SemanticRecommendation>)
                        redisTemplate.opsForValue().get(key);

        // cache hit: if the recommendation has been saved to cache
        if (cached != null) {
            System.out.println("Cache HIT for manga: " + key + ". Loaded recommendations from Redis");
            return cached;
        }

        // else cache miss: retrieve from database

        Map<Integer, List<Double>> embeddings = embeddingLoader.getEmbeddings(); // load embeddings

        List<Double> sourceEmbedding = embeddings.get(mangaId); // get list of mangaIds


        // null check for embeddings
        if (sourceEmbedding == null) {
            return new ArrayList<>();
        }

        List<SemanticRecommendation> results = new ArrayList<>();


        for (Integer otherId : embeddings.keySet()) {

            // don't calculate for the source manga itself
            if (otherId.equals(mangaId)) {
                System.out.println("Cache MISS for manga " + otherId);
                continue;
            }


            double similarity =
                    SimilarityCalculator.cosineSimilarity(
                            sourceEmbedding,
                            embeddings.get(otherId)
                    );

            MangaDetails manga = mangaMapper.getMangaDetailsById(otherId);

            // null check
            if (manga == null) {
                continue;
            }

            results.add(
                    new SemanticRecommendation(
                            manga, // pass in entire manga object into SemanticRecommendation
                            similarity
                    )
            );

        }
        results.sort(
                Comparator.comparing( // Comparator is an object that tells Java how to compare two things for sorting
                        SemanticRecommendation::getScore // method reference: compare by SemanticRecommendation.getScore()
                ).reversed() // we state that sorting is by REVERSE
        );

        List<SemanticRecommendation> topThree =
                new ArrayList<>(
                results.subList(0, 3)
                );

        redisTemplate.opsForValue().set(key, topThree);

        System.out.println("Computed and cached recommendations for manga: " + key);

        return topThree; // TODO add 24 hr expiry time?
    }
}

