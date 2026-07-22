package backend.controller;


import backend.model.Genre;
import backend.service.GenreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") //allows cross-origin smth
@RestController
@RequestMapping("/api/genres")
public class GenreController {


    private final GenreService service;


    public GenreController(GenreService service) {
        this.service = service;
    }


    @GetMapping
    public List<Genre> getGenres() {

        return service.getAllGenres();

    }

}