package backend.mapper;

import backend.model.Genre;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface GenreMapper {

    List<Genre> getAllGenres();

}