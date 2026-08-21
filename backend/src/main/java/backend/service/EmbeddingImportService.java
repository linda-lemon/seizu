/*
package backend.service;

import backend.mapper.EmbeddingMapper;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import javax.sql.DataSource;
import java.io.File;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.List;
import java.util.Map;

@Service
public class EmbeddingImportService {


    private final ObjectMapper objectMapper;
    private final EmbeddingMapper embeddingMapper;
    private final DataSource dataSource;


    public EmbeddingImportService(
            ObjectMapper objectMapper,
            EmbeddingMapper embeddingMapper,
            DataSource dataSource
    ) {
        this.objectMapper = objectMapper;
        this.embeddingMapper = embeddingMapper;
        this.dataSource = dataSource;
    }

    public void checkDatabase() throws Exception {

        Connection connection = dataSource.getConnection();

        System.out.println(
                "Database URL: "
                        + connection.getMetaData().getURL()
        );


        ResultSet result = connection
                .createStatement()
                .executeQuery(
                        "SELECT name FROM sqlite_master WHERE type='table'"
                );


        System.out.println("Tables:");

        while(result.next()) {
            System.out.println(
                    result.getString("name")
            );
        }


        connection.close();
    }

    public void importEmbeddings() throws Exception {

        File file = new File("D:\\ASUS\\Programming\\IntelliJ IDEA Projects\\MangaProject - SpringBoot\\backend\\src\\main\\resources\\embeddings.json");

        Map<String, List<Double>> embeddings =
                objectMapper.readValue(
                        file,
                        new TypeReference<>() {
                        }
                );

        for (Map.Entry<String, List<Double>> entry : embeddings.entrySet()) {

            int mangaId = Integer.parseInt(entry.getKey());

            String embeddingJson =
                    objectMapper.writeValueAsString(entry.getValue());

            embeddingMapper.insertEmbedding(
                    mangaId,
                    embeddingJson
            );
        }

        System.out.println("Finished importing embeddings.");
    }
}

*/
