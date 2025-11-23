package com.tecSchool.tecSchool.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "student")
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false, unique = false)
    private String name;

    @Column(name = "password", nullable = false, unique = false)
    private String password;

    @Column(name = "key", nullable = false, unique = false)
    private String key;

    @Column(name = "age", nullable = false, unique = false)
    private Integer age;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Calification> califications = new ArrayList<>();

    public List<Calification> getCalifications() {
        return califications;
    }

    public void setCalifications(List<Calification> califications) {
        this.califications = califications;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Room getRoom() {
        return room;
    }

    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getPassword(){return password;}
    public void setPassword(String password){this.password=password;}
    public String getKey(){return key;}
    public void setKey(String key){this.key=key;}
    public Integer getAge(){return age;}
    public void setAge(Integer age){this.age=age;}
}
