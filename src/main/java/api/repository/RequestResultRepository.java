package api.repository;

import api.model.RequestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequestResultRepository extends JpaRepository<RequestResult, Long> {

    List<RequestResult> findByIsSentFalse();
}
