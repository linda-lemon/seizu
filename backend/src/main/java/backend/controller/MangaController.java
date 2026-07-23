package backend.controller;

import backend.model.*;
import org.springframework.web.bind.annotation.*;

import backend.service.MangaService;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") //allows cross-origin smth
@RestController
@RequestMapping("/api/manga")
public class MangaController {


    private final MangaService service;


    public MangaController(MangaService service) {
        this.service = service;
    }


    @GetMapping("/{id}")
    public Manga getManga(@PathVariable int id) {

        return service.getMangaById(id);

    }

    @GetMapping("/{mangaId}/authors") // specify endpoint which this method is responsible for. Allows for react to connect to backend.
    public List<Author> getMangaAuthors(@PathVariable int mangaId) {

        return service.getMangaAuthors(mangaId);

    }

    @GetMapping("/{mangaId}/genres")
    public List<Genre> getMangaGenres(@PathVariable int mangaId) {

        return service.getMangaGenres(mangaId);

    }

    @GetMapping("/{mangaId}/themes")
    public List<Theme> getMangaThemes(@PathVariable int mangaId) {

        return service.getMangaThemes(mangaId);

    }

    @GetMapping("/{mangaId}/demographics")
    public List<Demographic> getMangaDemographics(@PathVariable int mangaId) {

        return service.getMangaDemographics(mangaId);

    }

    @GetMapping("/{mangaId}/serialisation")
    public List<Serialisation> getMangaSerialisation(@PathVariable int mangaId) {

        return service.getMangaSerialisation(mangaId);

    }

    @GetMapping
    public List<Manga> searchManga(

            @RequestParam(required = false) String q,

            @RequestParam(required = false) Integer author,

            @RequestParam(required = false) List<Integer> genre,

            @RequestParam(required = false) List<Integer> theme,

            @RequestParam(required = false) List<Integer> demographic,

            @RequestParam(required = false) List<Integer> serialisation,

            @RequestParam(defaultValue = "1") int page,

            @RequestParam(defaultValue = "21") int pageSize,

            @RequestParam(defaultValue = "any") String match

    ) {

        int offset = (page - 1) * pageSize; // Calculate offset inside Controller class which is passed on to service

        return service.search(
                q,
                author,
                genre,
                theme,
                demographic,
                serialisation,
                page,
                pageSize,
                offset,
                match
        );

    }
}