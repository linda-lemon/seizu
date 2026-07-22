package backend.service;

import backend.mapper.DemographicMapper;
import backend.model.Demographic;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DemographicService {

    private final DemographicMapper mapper;


    public DemographicService(DemographicMapper mapper) {
        this.mapper = mapper;
    }


    public List<Demographic> getAllDemographics() {

        return mapper.getAllDemographics();

    }

}