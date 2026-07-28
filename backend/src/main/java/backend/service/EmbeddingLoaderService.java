package backend.service;

import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/*
Reusable service which loads embeddings from JSON file using Jackson object
mapper, SpringBoot's standard JSON parser
 */
@Service
public class EmbeddingLoaderService{

    private final Map<Integer, List<Double>> embeddings;

    public EmbeddingLoaderService() throws IOException{

        try {

            ObjectMapper mapper = new ObjectMapper();

            InputStream input =
                    getClass().getResourceAsStream("/embeddings.json");

            if (input == null) {
                throw new IllegalStateException("embeddings.json not found in resources.");
            }

            embeddings = mapper.readValue(
                    input,
                    new TypeReference<Map<Integer, List<Double>>>() {}
            );

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to load embeddings.json", e
            );
        }
    }

    public Map<Integer, List<Double>> getEmbeddings() {
        return embeddings;
    }
}