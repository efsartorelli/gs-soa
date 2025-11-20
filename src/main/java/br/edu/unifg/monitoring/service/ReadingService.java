package br.edu.unifg.monitoring.service;

import br.edu.unifg.monitoring.domain.Reading;
import br.edu.unifg.monitoring.repository.ReadingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import br.edu.unifg.monitoring.domain.vo.ReadingValue;

@Service
public class ReadingService {

    private final ReadingRepository readingRepository;

    public ReadingService(ReadingRepository readingRepository) {
        this.readingRepository = readingRepository;
    }

    public List<Reading> getAll() {
        return readingRepository.findAll();
    }

    public Reading save(Double value) {
        return save(new ReadingValue(value));
    }

    public Reading save(ReadingValue valueVO) {
        Reading r = new Reading(valueVO.getValue());
        return readingRepository.save(r);
    }
}
