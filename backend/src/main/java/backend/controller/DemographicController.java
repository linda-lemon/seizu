package backend.controller;


import backend.model.Demographic;
import backend.service.DemographicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demographics") // plural or singular?
public class DemographicController {


    private final DemographicService service;

    public DemographicController(DemographicService service) {
        this.service = service;
    }


    @GetMapping
    public List<Demographic> getDemographics() {

        return service.getAllDemographics();

    }

}