package com.lld.bookmyshowkunal.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jdk.jfr.Enabled;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class City extends BaseModel {

    private String name;

    @OneToMany
    private List<Theatre> theatres;
}
