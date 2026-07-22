package backend.mapper;

import backend.model.Demographic;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DemographicMapper {

    List<Demographic> getAllDemographics();

}