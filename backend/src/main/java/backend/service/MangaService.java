package backend.service;

import backend.mapper.MangaMapper;
import backend.model.*;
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
        /*
        Pass through number of genres/ demographics searched for. Null check beforehand.
        */
        int genreCount = genres == null ? 0 : genres.size();
        int demographicCount = demographics == null ? 0 : demographics.size();

        return mapper.search(
                query,
                author,
                genres,
                genreCount,
                themes,
                demographics,
                demographicCount,
                serialisations,
                pageSize,
                offset,
                match
        );
    }

    public List<Author> getMangaAuthors(int mangaId) {

        return mapper.getMangaAuthors(mangaId);

    }

    public List<Genre> getMangaGenres(int mangaId) {

        return mapper.getMangaGenres(mangaId);

    }

    public List<Theme> getMangaThemes(int mangaId) {

        return mapper.getMangaThemes(mangaId);

    }

    public List<Demographic> getMangaDemographics(int mangaId) {

        return mapper.getMangaDemographics(mangaId);

    }

    public List<Serialisation> getMangaSerialisation(int mangaId) {

        return mapper.getMangaSerialisation(mangaId);

    }
}