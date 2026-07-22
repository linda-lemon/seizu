package backend.mapper;

import backend.model.Author;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AuthorMapper {

    List<Author> getAllAuthors();

    Author getAuthorById(int id);

    List<Author> searchAuthorByName(String query);

}