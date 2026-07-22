package backend.service;

import backend.mapper.GenreMapper;
import backend.model.Genre;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class GenreService {

    private final GenreMapper mapper;


    public GenreService(GenreMapper mapper) {
        this.mapper = mapper;
    }


    public List<Genre> getAllGenres() {

        return mapper.getAllGenres();

    }

}