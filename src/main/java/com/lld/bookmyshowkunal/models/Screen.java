package com.lld.bookmyshowkunal.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Screen extends BaseModel{

    private String name;

    @ManyToOne
    private Theatre theatre;

    @OneToMany
    private List<Seat> seats;

    @Enumerated(EnumType.STRING)
    private List<Feature> features;
}
