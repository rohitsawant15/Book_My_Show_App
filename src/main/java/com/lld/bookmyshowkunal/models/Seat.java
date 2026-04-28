package com.lld.bookmyshowkunal.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Entity
@Data
public class Seat extends BaseModel {

    private String seatName;

    private int rowVal;

    private int colVal;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;
}
