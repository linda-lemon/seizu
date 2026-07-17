package backend.service;

import backend.mapper.MangaMapper;
import backend.model.Manga;
import org.springframework.stereotype.Service;

@Service
public class MangaService {

    private final MangaMapper mapper;


    public MangaService(MangaMapper mapper) {
        this.mapper = mapper;
    }


    public Manga getMangaById(int id) {

        return mapper.getMangaById(id);

    }
}