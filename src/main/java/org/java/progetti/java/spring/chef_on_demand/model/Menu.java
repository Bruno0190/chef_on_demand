package org.java.progetti.java.spring.chef_on_demand.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;

@Entity
@Table(name = "menu")
public class Menu {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable= false)
    @Size(max = 50, message = "nome piatto max di 50 caratteri")
    private String name;




}
