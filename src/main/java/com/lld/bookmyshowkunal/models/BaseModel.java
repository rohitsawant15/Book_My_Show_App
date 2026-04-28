package com.lld.bookmyshowkunal.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Data
@MappedSuperclass
public class BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private Date CreatedAt;
    private Date updatedAt;
}
