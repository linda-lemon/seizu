package backend.controller;

import backend.model.*;
import backend.service.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") //allows cross-origin smth
@RestController
@RequestMapping("/api/manga")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(
            RecommendationService recommendationService
    ) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/{id}/recommendations")
    public List<Recommendation> recommendations(
            @PathVariable int id
    ) {

        return recommendationService.getRecommendations(id);

    }

}