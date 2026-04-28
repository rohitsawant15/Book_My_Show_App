package com.lld.bookmyshowkunal.models;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Movie extends BaseModel {

    private String title;
    private int year;
    private String director;
    private String genre;
    private int rating;
    private String description;

    @ElementCollection
    private List<Language> languages;
}
