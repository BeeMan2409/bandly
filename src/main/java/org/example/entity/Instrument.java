package org.example.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

@Entity
@Table(name = "instruments")
public class Instrument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", length = 16, nullable = false)
    private String name;

//    @Column(name = "type", length = 16, nullable = false)
//    private String type; // Сделать класс для типов или отказаться // Устаревший код


    public Instrument() {
    }

    public Instrument(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
