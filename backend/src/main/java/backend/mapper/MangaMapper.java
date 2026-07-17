/*
MyBatis - Replaces DAO layer
 */

package backend.mapper;

import backend.model.Manga;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MangaMapper {

    @Select("""
        SELECT *
        FROM manga
        WHERE manga_id = #{id}
    """)
    Manga getMangaById(int id);

}