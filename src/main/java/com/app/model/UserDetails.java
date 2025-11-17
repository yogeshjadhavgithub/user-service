package com.app.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long uid;
    
    private String name;
    private int age;
    private String emailId;
    private String password;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "aid")
    private Address address;
    @JsonManagedReference
    @OneToMany(mappedBy = "userDetails", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Contact> contact;
}
