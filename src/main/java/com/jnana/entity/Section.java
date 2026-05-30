package com.jnana.entity;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
public class Section {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String title;
private String videoUrl;
@ManyToOne
private Course course;
}