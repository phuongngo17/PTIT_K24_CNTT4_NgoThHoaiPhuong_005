package org.example.hnk24cntt4ngothihoaiphuong005.dto;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;

public class AttractionDTO {

    private Long id;

    @NotBlank
    @Size(min = 10, max = 200)
    private String name;

    @NotBlank
    private String location;

    private String description;

    @Min(1)
    @Max(5)
    private Double rating;

    private MultipartFile file;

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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}