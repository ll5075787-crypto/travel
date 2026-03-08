package com.travel.service;

import com.travel.dto.GuideDTO;
import com.travel.dto.RouteDTO;
import com.travel.entity.Guide;
import com.travel.entity.Route;
import com.travel.repository.RouteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RouteService {

    private final RouteRepository routeRepository;

    public RouteService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    @Transactional(readOnly = true)
    public List<RouteDTO> findAll() {
        return routeRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public RouteDTO findById(Long id) {
        return routeRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    private RouteDTO toDTO(Route route) {
        RouteDTO dto = new RouteDTO();
        dto.setId(route.getId());
        dto.setName(route.getName());
        dto.setDescription(route.getDescription());
        dto.setCoverImage(route.getCoverImage());
        if (route.getGuides() != null) {
            dto.setGuides(route.getGuides().stream()
                    .map(this::toGuideDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    private GuideDTO toGuideDTO(Guide guide) {
        GuideDTO dto = new GuideDTO();
        dto.setId(guide.getId());
        dto.setTitle(guide.getTitle());
        dto.setContent(guide.getContent());
        dto.setCoverImage(guide.getCoverImage());
        dto.setCreatedAt(guide.getCreatedAt());
        dto.setRouteId(guide.getRoute() != null ? guide.getRoute().getId() : null);
        dto.setRouteName(guide.getRoute() != null ? guide.getRoute().getName() : null);
        return dto;
    }
}
