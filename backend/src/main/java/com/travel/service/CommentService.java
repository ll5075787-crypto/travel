package com.travel.service;

import com.travel.dto.CommentDTO;
import com.travel.entity.Comment;
import com.travel.entity.Guide;
import com.travel.repository.CommentRepository;
import com.travel.repository.GuideRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final GuideRepository guideRepository;

    public CommentService(CommentRepository commentRepository, GuideRepository guideRepository) {
        this.commentRepository = commentRepository;
        this.guideRepository = guideRepository;
    }

    public List<CommentDTO> findByGuideId(Long guideId) {
        return commentRepository.findByGuideIdOrderByCreatedAtAsc(guideId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CommentDTO create(CommentDTO dto) {
        Guide guide = guideRepository.findById(dto.getGuideId())
                .orElseThrow(() -> new RuntimeException("Guide not found: " + dto.getGuideId()));
        Comment comment = new Comment();
        comment.setAuthor(dto.getAuthor());
        comment.setContent(dto.getContent());
        comment.setGuide(guide);
        comment = commentRepository.save(comment);
        return toDTO(comment);
    }

    private CommentDTO toDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId());
        dto.setAuthor(comment.getAuthor());
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setGuideId(comment.getGuide() != null ? comment.getGuide().getId() : null);
        return dto;
    }
}
