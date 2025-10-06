package com.example.insurance.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name ="user_id")
    @JsonIgnore
    private User user;


    private String name;
    private String type; // life, health, auto, home
    private Double premium;
    private String benefits;
    public User getUser(){
        return user;
    }
    public void setUser(User user){
        this.user=user;
    }

    // Getters and Setters
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name){
         this.name = name;
    }
    public  String getType(){
        return type;
    }
    public void setType(String type){
        this.type =type;
    }
    public Double getPremium(){
        return premium;
    }
    public void setPremium(Double premium){
        this.premium =premium;
    }
    public  String getBenefits(){
        return benefits;
    }
    public void setBenefits(String benefits){
        this.benefits=benefits;
    }

}
