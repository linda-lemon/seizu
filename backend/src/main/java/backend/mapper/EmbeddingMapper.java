package backend.mapper;

import backend.model.MangaEmbedding;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface EmbeddingMapper {

    List<MangaEmbedding> getAllEmbeddings();

}