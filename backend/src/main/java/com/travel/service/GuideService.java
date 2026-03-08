package com.travel.service;

import com.travel.dto.CommentDTO;
import com.travel.dto.GuideDTO;
import com.travel.entity.Guide;
import com.travel.entity.Route;
import com.travel.repository.GuideRepository;
import com.travel.repository.RouteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuideService {

    private final GuideRepository guideRepository;
    private final RouteRepository routeRepository;

    public GuideService(GuideRepository guideRepository, RouteRepository routeRepository) {
        this.guideRepository = guideRepository;
        this.routeRepository = routeRepository;
    }

    public List<GuideDTO> findAll() {
        return guideRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<GuideDTO> findByRouteId(Long routeId) {
        return guideRepository.findByRouteIdOrderByCreatedAtDesc(routeId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public GuideDTO findById(Long id) {
        return guideRepository.findById(id)
                .map(this::toDTOWithComments)
                .orElse(null);
    }

    private GuideDTO toDTO(Guide guide) {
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

    private GuideDTO toDTOWithComments(Guide guide) {
        GuideDTO dto = toDTO(guide);
        if (guide.getComments() != null) {
            dto.setComments(guide.getComments().stream()
                    .map(c -> {
                        CommentDTO cdto = new CommentDTO();
                        cdto.setId(c.getId());
                        cdto.setAuthor(c.getAuthor());
                        cdto.setContent(c.getContent());
                        cdto.setCreatedAt(c.getCreatedAt());
                        cdto.setGuideId(guide.getId());
                        return cdto;
                    })
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}
