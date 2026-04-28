package com.lld.bookmyshowkunal.models;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity(name= "shows")
public class Show extends BaseModel {

    @ManyToOne
    private  Movie movie;

    @ManyToOne
    private Theatre theatre;

    @ManyToOne
    private Screen screen;

    private Date startTime;

    private Date endTime;

    @OneToMany
    private List<ShowSeat> showSeats;

    @OneToMany
    private List<ShowSeatType> showSeatTypes;
}
