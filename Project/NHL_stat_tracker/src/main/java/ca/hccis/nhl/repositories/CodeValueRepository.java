package ca.hccis.nhl.repositories;

import ca.hccis.nhl.jpa.entity.CodeValue;
import ca.hccis.nhl.jpa.entity.CodeValueId;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodeValueRepository extends CrudRepository<CodeValue, CodeValueId> {
}