package com.erp.manufacturing.quality;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DefectController {

    private final DefectService service;

    @PostMapping("/defects")
    public ResponseEntity<Defect> create(@Valid @RequestBody DefectRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping("/stage-logs/{stageLogId}/defects")
    public List<Defect> getByStageLog(@PathVariable Long stageLogId) {
        return service.getByStageLog(stageLogId);
    }
}
