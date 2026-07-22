package backend.service;

import backend.mapper.MangaMapper;
import backend.model.Manga;
import org.springframework.stereotype.Service;

import java.util.List;

/*
I don't really understand the use of the service layer. It feels like I'm just passing through multiple identical classes.
 */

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
            int offset,
            String match
    ) {
        return mapper.search(
                query,
                author,
                genres,
                genres.size(), /*pass in number of genres searched for*/
                themes,
                demographics,
                serialisations,
                pageSize,
                offset,
                match
        );
    }
}