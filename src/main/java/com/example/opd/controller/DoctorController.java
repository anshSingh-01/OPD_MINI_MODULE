package com.example.opd.controller;

import com.example.opd.dto.DoctorResponse;
import com.example.opd.service.DoctorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService service;
    public DoctorController(DoctorService service) { this.service = service; }
    @GetMapping public List<DoctorResponse> list() { return service.list(); }
}
