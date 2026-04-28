package com.lld.bookmyshowkunal.models;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class ShowSeatType extends  BaseModel{

    @ManyToOne
    private Show show;

    private SeatType seatType;

    private int price;
}
