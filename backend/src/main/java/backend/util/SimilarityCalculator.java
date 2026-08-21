package backend.util;

import java.util.List;

/*
This class uses the cosine similarity formula to calculate the distance (angle) between two vectors,
thus calculating the similarity between the embeddings of two different mangas.

Very efficient because each comparison is just a loop over 384 values.
 */

public class SimilarityCalculator {


    public static double cosineSimilarity(
            List<Double> a, // the vector embeddings of manga A
            List<Double> b // vector embeddings of manga B
    ) {

        double dot = 0; // dot product
        double normA = 0; // magnitude of vector A (mod A)
        double normB = 0; // magnitude of vector B (mod B)


        for(int i = 0; i < a.size(); i++) {

            dot += a.get(i) * b.get(i); // compute dot product

            normA += a.get(i) * a.get(i); // a^2 + b^2 + c^2 ...

            normB += b.get(i) * b.get(i);

        }


        return dot /
                (Math.sqrt(normA) * Math.sqrt(normB)); // divide the two to get the cosine similarity!
    }
}