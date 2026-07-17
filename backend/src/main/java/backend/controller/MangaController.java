package backend.controller;

import org.springframework.web.bind.annotation.*;

import backend.model.Manga;
import backend.service.MangaService;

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
}