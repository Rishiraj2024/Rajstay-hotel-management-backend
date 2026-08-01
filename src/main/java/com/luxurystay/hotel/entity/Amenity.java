package com.luxurystay.hotel.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "amenities")
public class Amenity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false, length = 100)
    private String name;

    @Column(name = "icon_class", length = 50)
    private String iconClass;

    @Column(columnDefinition = "TEXT")
    private String description;

    public Amenity() {}

    public Amenity(String name, String iconClass) {
        this.name = name;
        this.iconClass = iconClass;
    }

    public Amenity(String name, String iconClass, String description) {
        this.name = name;
        this.iconClass = iconClass;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIconClass() {
        return iconClass;
    }

    public void setIconClass(String iconClass) {
        this.iconClass = iconClass;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
