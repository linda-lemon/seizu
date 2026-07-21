package backend.service;

import backend.mapper.MangaMapper;
import backend.model.Manga;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MangaService {

    private final MangaMapper mapper;


    public MangaService(MangaMapper mapper) {
        this.mapper = mapper;
    }


    public Manga getMangaById(int id) {

        return mapper.getMangaById(id);

    }

    // --- Search manga ---

    public List<Manga> search(
            String query,
            Integer author,
            List<Integer> genres,
            List<Integer> themes,
            List<Integer> demographics,
            List<Integer> serialisations,
            int page,
            int pageSize,
            int offset
    ) {
        return mapper.search(
                query,
                author,
                genres,
                themes,
                demographics,
                serialisations,
                pageSize,
                offset
        );
    }
}