package org.rothurtech.hibernatemappingdemo.models;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "professor")
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;

    // bidirectional for navigation & cascading
    //@OneToMany(mappedBy = "professor") // "professor" refers to the field name in the Course class
    // private List<Courses> courses;
}
