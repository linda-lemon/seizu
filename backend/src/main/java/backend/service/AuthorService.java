package backend.service;

import backend.mapper.AuthorMapper;
import backend.model.Author;
import backend.model.Manga;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AuthorService {

    private final AuthorMapper mapper;


    public AuthorService(AuthorMapper mapper) {
        this.mapper = mapper;
    }


    public List<Author> getAllAuthors() {

        return mapper.getAllAuthors();

    }

    public Author getAuthorById(int id) {

        return mapper.getAuthorById(id);

    }

    public List<Author> searchAuthorByName(String query) {

        return mapper.searchAuthorByName(query);

    }

}