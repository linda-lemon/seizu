package backend.controller;

import backend.model.SemanticRecommendation;
import backend.service.SemanticRecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manga")
@CrossOrigin(origins = "http://localhost:5173")
public class SemanticRecommendationController {

    private final SemanticRecommendationService service;

    public SemanticRecommendationController(
            SemanticRecommendationService service
    ) {
        this.service = service;
    }

    @GetMapping("/{id}/semantic-recommendations")
    public List<SemanticRecommendation> getRecommendations(
            @PathVariable int id
    ) {

        return service.getSemanticRecommendations(id);

    }

}