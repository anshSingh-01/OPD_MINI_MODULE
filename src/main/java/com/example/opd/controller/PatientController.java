package com.example.opd.controller;

import com.example.opd.dto.*;
import com.example.opd.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PatientResponse register(@Valid @RequestBody PatientRequest request) { return service.register(request); }
    @GetMapping
    public List<PatientResponse> list(@RequestParam(required = false) String search) { return service.list(search); }
}
