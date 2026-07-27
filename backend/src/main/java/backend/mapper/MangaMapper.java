/*
MyBatis - Replaces DAO layer

Dynamically created SQL is placed in separate XML file - passed up through here.
 */

package backend.mapper;

import backend.model.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MangaMapper {

    List<MangaDetails> getAllMangaDetails();

    Manga getMangaById(int id);

    MangaDetails getMangaDetailsById(int id);

    List<Author> getMangaAuthors(int mangaId);

    List<Genre> getMangaGenres(int mangaId);

    List<Theme> getMangaThemes(int mangaId);

    List<Demographic> getMangaDemographics(int mangaId);

    List<Serialisation> getMangaSerialisation(int mangaId);

//    Mapping variables used in MangaMapper.xml to the received parameters from the search query
    List<Manga> search(
            @Param("query") String query,
            @Param("author") Integer author,
            @Param("genres") List<Integer> genres,
            @Param("genreCount") int genreCount, /*pass in number of genres searched for*/
            @Param("themes") List<Integer> themes,
            @Param("demographics") List<Integer> demographics,
            @Param("demographicCount") int demographicCount,
            @Param("serialisations") List<Integer> serialisations,
            @Param("limit") int limit,
            @Param("offset") int offset,
            @Param("match") String match
    );

}