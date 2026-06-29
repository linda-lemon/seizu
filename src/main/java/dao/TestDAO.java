package dao;

import model.Manga;
import model.Author;
import model.Genre;
import model.Theme;

import java.util.List;

public class TestDAO {

    static void main(String[] args) throws Exception {

        MangaDAO dao = new MangaDAO();
        AuthorDAO authorDao = new AuthorDAO();
        GenreDAO genreDAO = new GenreDAO();
        ThemeDAO themeDAO = new ThemeDAO();

        Manga manga1 = dao.getRandomManga();
//        System.out.println("getRandomManga: " + manga1);

        Manga manga2 = dao.getMangaById(1);
        System.out.println("getMangaById: " + manga2); //returns monster

        List<Manga> manga3 = dao.searchByTitle("berserk");
//        System.out.println(manga3.size());
//        for (Manga m:manga3){
//            System.out.println(m);
//            }

        List<Manga> manga4 = dao.getByGenre(1);
//        System.out.println(manga4.size());
//        for (Manga m:manga4){
//            System.out.println(m);
//            }

        List<Manga> manga5 = dao.getByTheme(1);
//        System.out.println(manga5.size());
//        for (Manga m:manga5){
//            System.out.println(m);
//        }

        List<Author> authors = authorDao.getAuthorsForManga(1);
//        for (Author a : authors) {
//            System.out.println(a);
//        }

        List<Manga> manga6 = dao.getByAuthor(1877);
//        System.out.println(manga6.size());
//        for (Manga m : manga6){
//            System.out.println(m);
//        }

        List<Genre> genres = genreDAO.getGenresForManga(1);
        for (Genre g : genres) {
            System.out.println(g);
        }

        List<Theme> themes = themeDAO.getThemesForManga(1);
        for (Theme t : themes) {
            System.out.println(t);
        }

    }
}