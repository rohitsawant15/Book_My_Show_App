package com.lld.bookmyshowkunal.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.awt.print.Book;
import java.util.List;

@Entity(name = "users")
@Getter
@Setter
public class User extends BaseModel{

    private String username;

    private String email;

    private String password;

    @OneToMany
    private List<Booking> bookings;
}
