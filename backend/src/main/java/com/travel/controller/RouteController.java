package com.travel.controller;

import com.travel.dto.RouteDTO;
import com.travel.service.RouteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @GetMapping
    public List<RouteDTO> findAll() {
        return routeService.findAll();
    }

    @GetMapping("/{id}")
    public RouteDTO findById(@PathVariable Long id) {
        return routeService.findById(id);
    }
}
