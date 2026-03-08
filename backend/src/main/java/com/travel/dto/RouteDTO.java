package com.travel.dto;

import java.util.List;

public class RouteDTO {

    private Long id;
    private String name;
    private String description;
    private String coverImage;
    private List<GuideDTO> guides;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public List<GuideDTO> getGuides() {
        return guides;
    }

    public void setGuides(List<GuideDTO> guides) {
        this.guides = guides;
    }
}
