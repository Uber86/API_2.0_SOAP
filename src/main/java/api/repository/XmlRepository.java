package api.repository;

import api.model.XmlFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface XmlRepository extends JpaRepository<XmlFile, Long> {
}
