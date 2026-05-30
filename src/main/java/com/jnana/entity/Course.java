package com.jnana.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
@Entity
@Data
public class Course {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String title;
private String description;
@OneToMany(mappedBy="course", cascade=CascadeType.ALL)
private List<Section> sections;
}