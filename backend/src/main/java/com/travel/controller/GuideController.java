package com.travel.controller;

import com.travel.dto.GuideDTO;
import com.travel.service.GuideService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guides")
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
public class GuideController {

    private final GuideService guideService;

    public GuideController(GuideService guideService) {
        this.guideService = guideService;
    }

    @GetMapping
    public List<GuideDTO> findAll() {
        return guideService.findAll();
    }

    @GetMapping("/{id}")
    public GuideDTO findById(@PathVariable Long id) {
        return guideService.findById(id);
    }

    @GetMapping("/route/{routeId}")
    public List<GuideDTO> findByRouteId(@PathVariable Long routeId) {
        return guideService.findByRouteId(routeId);
    }
}
