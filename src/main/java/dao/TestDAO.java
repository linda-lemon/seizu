package dao;

public class TestDAO {

    static void main(String[] args) throws Exception {

        MangaDAO dao = new MangaDAO();
        AuthorDAO authorDao = new AuthorDAO();
        GenreDAO genreDAO = new GenreDAO();
        ThemeDAO themeDAO = new ThemeDAO();
        DemographicDAO demoDAO = new DemographicDAO();
        SerialisationDAO serialDAO = new SerialisationDAO();

//        Manga manga1 = dao.getRandomManga();
//        System.out.println("getRandomManga: " + manga1);
//
//        Manga manga2 = dao.getMangaById(1);
//        System.out.println("getMangaById: " + manga2); //returns monster
//
//        List<Manga> manga3 = dao.searchByTitle("berserk");
//        System.out.println(manga3.size());
//        for (Manga m:manga3){
//            System.out.println(m);
//            }
//
//        List<Manga> manga4 = dao.getByGenre(1);
//        System.out.println(manga4.size());
//        for (Manga m:manga4){
//            System.out.println(m);
//            }
//
//        List<Manga> manga5 = dao.getByTheme(1);
//        System.out.println(manga5.size());
//        for (Manga m:manga5){
//            System.out.println(m);
//        }
//
//        List<Author> authors = authorDao.getAuthorsForManga(1);
//        for (Author a : authors) {
//            System.out.println(a);
//        }
//
//        List<Manga> manga6 = dao.getByAuthor(1877);
//        System.out.println(manga6.size());
//        for (Manga m : manga6){
//            System.out.println(m);
//        }
//
//        List<Genre> genres = genreDAO.getGenresForManga(1);
//        for (Genre g : genres) {
//            System.out.println(g);
//        }
//
//        List<Theme> themes = themeDAO.getThemesForManga(1);
//        for (Theme t : themes) {
//            System.out.println(t);
//        }
//
//        List<Demographic> demographics = demoDAO.getDemographicsForManga(1);
//        for (Demographic d : demographics) {
//            System.out.println(d);
//        }
//
//        List<Serialisation> serialisations = serialDAO.getSerialisationsForManga(1);
//        for (Serialisation s : serialisations) {
//            System.out.println(s);
//        }
//
//        List<Manga> manga7 = dao.getByDemographic(1);
//        System.out.println(manga7.size());
//        for (Manga m : manga7){
//            System.out.println(m);
//            List<Demographic> demographics = demoDAO.getDemographicsForManga(1);
//            for (Demographic d : demographics) {
//                  System.out.println(d);
//              }
//        }
//
//        List<Manga> manga8 = dao.getBySerialisation(1);
//        System.out.println(manga8.size());
//        for (Manga m : manga8){
//            System.out.println(m);
//            List<Serialisation> serialisations = serialDAO.getSerialisationsForManga(m.mangaId());
//            for (Serialisation s : serialisations) {
//                System.out.println(s);
//            }
//        }

    }
}