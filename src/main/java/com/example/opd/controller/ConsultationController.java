package com.example.opd.controller;

import com.example.opd.dto.*;
import com.example.opd.service.ConsultationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api")
public class ConsultationController {
    private final ConsultationService service;
    public ConsultationController(ConsultationService service) { this.service = service; }
    @PostMapping("/appointments/{id}/consultation") @ResponseStatus(HttpStatus.CREATED)
    public ConsultationResponse complete(@PathVariable Long id, @Valid @RequestBody ConsultationRequest request) { return service.complete(id, request); }
    @GetMapping("/patients/{id}/consultations")
    public List<ConsultationResponse> history(@PathVariable Long id) { return service.history(id); }
}
