package br.edu.unifg.monitoring.repository;

import br.edu.unifg.monitoring.domain.Reading;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadingRepository extends JpaRepository<Reading, Long> {
}
