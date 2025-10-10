package api.repository;

import api.model.GetRequestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GetRequestResultRepository extends JpaRepository<GetRequestResult, Long> {
}
