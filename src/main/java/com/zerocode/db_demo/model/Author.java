package com.zerocode.db_demo.model;

import com.zerocode.db_demo.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "authors")
@Data
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long authorId;
    private String name;
    private Gender gender;
    private LocalDate dateOfBirth;
    private String country;

    @ManyToMany(mappedBy = "authors")
    private List<Book> books;


}
