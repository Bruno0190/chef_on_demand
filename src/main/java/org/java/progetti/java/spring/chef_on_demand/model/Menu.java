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
    @NotBlank(message = "Il nome è obbligatorio")
    @Size(max = 50, message = "nome piatto max di 50 caratteri")
    private String nome;

    @Column(nullable= true)
    @Size(max = 500, message = "descrizione menu max di 500 caratteri")
    private String descrizione;

    @Column(nullable= false)
    @NotNull
    @DecimalMin(value = "10.0", message = "Il prezzo deve essere minimo 10,00 €")
    @DecimalMax(value = "30.0", message = "Il prezzo deve essere massimo 30,00 €")
    private Double prezzoApersona;

    @Column(nullable= false)
    @Min(1)
    @Max(20)
    @NotNull
    private Integer minOspiti;
    
    @Column(nullable= false)
    @Min(1)
    @Max(20)
    @NotNull
    private Integer maxOspiti;

    @Column(nullable= false)
    @NotBlank(message = "foto obbligatoria")
    private String foto;

    @ManyToOne
    @JoinColumn(name = "chef_id", nullable = false)
    private Chef chef;

    @ManyToMany()
    @JoinTable(
        name = "menu_piatti",
        joinColumns = @JoinColumn(name = "menu_id"),
        inverseJoinColumns = @JoinColumn(name = "piatto_id")
    )
    private List<Piatto> piatti = new ArrayList<>();

    public Menu() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public Double getPrezzoApersona() {
        return prezzoApersona;
    }

    public void setPrezzoApersona(Double prezzoApersona) {
        this.prezzoApersona = prezzoApersona;
    }

    public Integer getMinOspiti() {
        return minOspiti;
    }

    public void setMinOspiti(Integer minOspiti) {
        this.minOspiti = minOspiti;
    }

    public Integer getMaxOspiti() {
        return maxOspiti;
    }

    public void setMaxOspiti(Integer maxOspiti) {
        this.maxOspiti = maxOspiti;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public Chef getChef() {
        return chef;
    }

    public void setChef(Chef chef) {
        this.chef = chef;
    }

    public List<Piatto> getPiatti() {
        return piatti;
    }

    public void setPiatti(List<Piatto> piatti) {
        this.piatti = piatti;
    }

}
