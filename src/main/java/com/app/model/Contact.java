package com.app.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long cid;
    private String githubId;
    private String linkedInID;
    private long mobileNumber;
    @ManyToOne()
    @JoinColumn(name = "UserDetails_id")
    @JsonBackReference
    private UserDetails userDetails;
}
