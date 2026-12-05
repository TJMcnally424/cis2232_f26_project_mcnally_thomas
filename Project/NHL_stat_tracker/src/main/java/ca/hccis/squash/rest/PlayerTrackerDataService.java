package ca.hccis.squash.rest;

import ca.hccis.squash.bo.PlayerTrackerBO;
import ca.hccis.squash.bo.SkillsAssessmentSquashTechnicalBO;
import ca.hccis.squash.jpa.entity.PlayerTrackerData;
import ca.hccis.squash.jpa.entity.SkillsAssessmentSquashTechnical;
import ca.hccis.squash.repositories.PlayerTrackerDataRepository;
import ca.hccis.squash.repositories.SkillsAssessmentSquashTechnicalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for accessing using REST.
 *
 * @author BJM
 * @since 20251110
 */
@RestController
@RequestMapping("/api/PTDService/v1/assessments")
public class PlayerTrackerDataService {

    private final PlayerTrackerDataRepository repo;

    @Autowired
    public PlayerTrackerDataService(PlayerTrackerDataRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<List<PlayerTrackerData>> getAll() {

        Iterable<PlayerTrackerData> assessmentsIterable = repo.findAll();
        List<PlayerTrackerData> assessments = new ArrayList<>();
        assessmentsIterable.forEach(assessments::add);

        if (assessments == null || assessments.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(assessments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerTrackerData> getById(@PathVariable Integer id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.noContent().build());
    }

    @PostMapping
    public ResponseEntity<PlayerTrackerData> create(
            @RequestBody PlayerTrackerData obj) {

        PlayerTrackerBO.totalPoints(obj);
        PlayerTrackerBO.scoringPercentage(obj);
        PlayerTrackerBO.pointsPerGame(obj);

        PlayerTrackerData saved = repo.save(obj);

        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlayerTrackerData> update(
            @PathVariable Integer id,
            @RequestBody PlayerTrackerData obj) {

        obj.setId(id);
        PlayerTrackerBO.totalPoints(obj);
        PlayerTrackerBO.scoringPercentage(obj);
        PlayerTrackerBO.pointsPerGame(obj);

        return ResponseEntity.ok(repo.save(obj));
    }
}