package backend.service;

import backend.mapper.EmbeddingMapper;
import backend.model.MangaEmbedding;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
Reusable service which loads embeddings from JSON file using Jackson object
mapper, SpringBoot's standard JSON parser
 */

@Service
public class EmbeddingLoaderService {

    private final EmbeddingMapper mapper;

    private Map<Integer, List<Double>> embeddings;

    private final ObjectMapper objectMapper;

    private final RedisTemplate<String, Object> redisTemplate;

    private static final String CACHE_KEY = "all_embeddings"; // Redis cache key

    public EmbeddingLoaderService(EmbeddingMapper mapper, ObjectMapper objectMapper,
                                  RedisTemplate<String, Object> redisTemplate
    ) {
        this.mapper = mapper;
        this.objectMapper = objectMapper;
        this.redisTemplate = redisTemplate;

        loadEmbeddings();
    }


    private void loadEmbeddings() {

        // Cache HIT: Check Redis cache first, before loading SQLite and creating HashMap

        try {

            @SuppressWarnings("unchecked")
            Map<Integer, List<Double>> cached = (Map<Integer, List<Double>>) redisTemplate.opsForValue().get(CACHE_KEY); // omg... casting


            if (cached != null) {

                embeddings = cached;

                System.out.println(
                        "Cache HIT on Spring startup: Loaded " + embeddings.size() + " embeddings from Redis"
                );

                return;
            }
        } catch(Exception e) {

            throw new RuntimeException(e);

        }

        // Cache MISS: Load embeddings from database into new HashMap

        System.out.println("Cache MISS on Spring startup: Load embeddings from database");

        embeddings = new HashMap<>();

        try {
            List<MangaEmbedding> rows = mapper.getAllEmbeddings();

            System.out.println("Rows from database: " + rows.size()); // debug


            for (MangaEmbedding row : rows) {

                List<Double> vector =
                        objectMapper.readValue(
                                row.getEmbedding(),
                                new TypeReference<List<Double>>() {
                                }
                        );


                embeddings.put(
                        row.getMangaId(),
                        vector
                );
            }

            // Save to Redis after loading embeddings

            redisTemplate.opsForValue()
                    .set(
                            CACHE_KEY, // add cache key to embeddings
                            embeddings
                    );


            System.out.println("Saved " + rows.size() + " embeddings to Redis");


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Map<Integer, List<Double>> getEmbeddings() {

        return embeddings;

    }
}