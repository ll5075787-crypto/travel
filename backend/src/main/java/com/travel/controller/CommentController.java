package com.travel.controller;

import com.travel.dto.CommentDTO;
import com.travel.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/guide/{guideId}")
    public List<CommentDTO> findByGuideId(@PathVariable Long guideId) {
        return commentService.findByGuideId(guideId);
    }

    @PostMapping
    public CommentDTO create(@RequestBody CommentDTO dto) {
        return commentService.create(dto);
    }
}
