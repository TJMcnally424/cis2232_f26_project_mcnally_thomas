package ca.hccis.squash.graphql;

import ca.hccis.squash.bo.PlayerTrackerBO;
import ca.hccis.squash.repositories.PlayerTrackerDataRepository;
import ca.hccis.squash.jpa.entity.PlayerTrackerData;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class PlayerTrackerDataGraphQLController {

    private final PlayerTrackerDataRepository repo;

    public PlayerTrackerDataGraphQLController(PlayerTrackerDataRepository repo) {
        this.repo = repo;
    }

    @QueryMapping
    public List<PlayerTrackerData> assessments() {
        List<PlayerTrackerData> all = new ArrayList<>();
        repo.findAll().forEach(all::add);
        return all;
    }

    @QueryMapping
    public PlayerTrackerData assessmentById(@Argument Integer id) {
        Optional<PlayerTrackerData> opt = repo.findById(id);
        return opt.orElse(null);
    }

    @QueryMapping
    public List<PlayerTrackerData> findByFirstName(@Argument String name) {
        return repo.findByPlayerFirstNameContaining(name);
    }

    @QueryMapping
    public List<PlayerTrackerData> findByLastName(@Argument String name) {
        return repo.findByPlayerLastNameContaining(name);
    }

    @MutationMapping
    public PlayerTrackerData createAssessment(@Argument PlayerTrackerDataInput input) {
        PlayerTrackerData entity = input.toEntity();

        PlayerTrackerBO.totalPoints(entity);
        PlayerTrackerBO.pointsPerGame(entity);
        PlayerTrackerBO.scoringPercentage(entity);
        return repo.save(entity);
    }

    @MutationMapping
    public PlayerTrackerData updateAssessment(@Argument Integer id, @Argument PlayerTrackerDataInput input) {
        PlayerTrackerData entity = input.toEntity();
        entity.setId(id);
        PlayerTrackerBO.totalPoints(entity);
        PlayerTrackerBO.pointsPerGame(entity);
        PlayerTrackerBO.scoringPercentage(entity);
        return repo.save(entity);
    }

    @MutationMapping
    public Boolean deleteAssessment(@Argument Integer id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}