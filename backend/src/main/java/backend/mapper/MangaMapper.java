/*
MyBatis - Replaces DAO layer

Dynamically created SQL is placed in separate XML file - passed up through here.
 */

package backend.mapper;

import backend.model.Manga;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MangaMapper {

    Manga getMangaById(int id);


    List<Manga> search(
            @Param("query") String query,
            @Param("author") Integer author,
            @Param("genres") List<Integer> genres,
            @Param("genreCount") int genreCount, /*pass in number of genres searched for*/
            @Param("themes") List<Integer> themes,
            @Param("demographics") List<Integer> demographics,
            @Param("serialisations") List<Integer> serialisations,
            @Param("limit") int limit,
            @Param("offset") int offset,
            @Param("match") String match
    );

}