package backend.controller;


import backend.model.Author;
import backend.service.AuthorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") //allows cross-origin smth
@RestController
@RequestMapping("/api/authors")
public class AuthorController {


    private final AuthorService service;


    public AuthorController(AuthorService service) {
        this.service = service;
    }


    @GetMapping /*What exactly does @GetMapping do?*/
    public List<Author> getAuthors(

            @RequestParam(required = false) String q

    ) {

        if (q == null || q.isBlank()) {
            return service.getAllAuthors();
        }

        return service.searchAuthorByName(q);
    }

    @GetMapping("/{id}")
    public Author getAuthorById(@PathVariable int id) {

        return service.getAuthorById(id);

    }

}