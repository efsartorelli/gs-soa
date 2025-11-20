package br.edu.unifg.monitoring.controller;

import br.edu.unifg.monitoring.domain.Reading;
import br.edu.unifg.monitoring.dto.ReadingCreateDTO;
import br.edu.unifg.monitoring.dto.ReadingDTO;
import br.edu.unifg.monitoring.service.NotificationService;
import br.edu.unifg.monitoring.service.ReadingService;
import br.edu.unifg.monitoring.domain.vo.ReadingValue;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/monitor")
public class ReadingController {

    private final ReadingService readingService;
    private final NotificationService notificationService;

    public ReadingController(ReadingService readingService, NotificationService notificationService) {
        this.readingService = readingService;
        this.notificationService = notificationService;
    }

    @GetMapping("/readings")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<List<ReadingDTO>> getAll() {
        List<ReadingDTO> dtos = readingService.getAll().stream().map(r -> {
            ReadingDTO d = new ReadingDTO();
            d.setId(r.getId()); d.setValue(r.getValue()); d.setCreatedAt(r.getCreatedAt());
            return d;
        }).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/readings")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> addReading(@jakarta.validation.Valid @org.springframework.web.bind.annotation.RequestBody ReadingCreateDTO dto) {
        // use Value Object to enforce invariants
        ReadingValue valueVO = new ReadingValue(dto.getValue());
        Reading saved = readingService.save(valueVO);
        notificationService.notify("Nova leitura: " + saved.getValue());
        return ResponseEntity.ok().body(java.util.Map.of("message", "Leitura adicionada com sucesso!", "id", saved.getId()));
    }
}
