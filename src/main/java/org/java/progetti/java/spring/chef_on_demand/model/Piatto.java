package org.java.progetti.java.spring.chef_on_demand.model;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;



@Entity
@Table(name = "piatti") 
public class Piatto {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    @NotBlank(message = "Il nome è obbligatorio")
    private String nome;

    @Column(nullable = false, length = 1000)
    @NotBlank(message = "La descrizione è obbligatoria")
    private String descrizione;

    public enum Categoria{Antipasto, Primo, Secondo, Dolce, Contorno};
    @Enumerated(EnumType.STRING)
    @NotNull
    private Categoria categoria;

    @Column(nullable = false)
    @DecimalMin(value = "10.0", message = "Il prezzo deve essere minimo 10,00 €")
    @DecimalMax(value = "500.0", message = "Il prezzo deve essere massimo 500,00 €")
    private Double prezzo;

    @Column(nullable = false)
    @NotBlank(message = "foto obbligatoria")
    private String foto;

    @ManyToOne
    @JoinColumn(name = "chef_id", nullable = false)
    private Chef chef;

    @ManyToMany(mappedBy = "piatti")
    private List<Menu> menu;

    public Piatto() {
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

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto){
        this.foto = foto;
    }

    public Chef getChef() {
        return chef;
    }

    public void setChef(Chef chef) {
        this.chef = chef;
    }

    public List<Menu> getMenu() {
        return menu;
    }

    public void setMenu(List<Menu> menu) {
        this.menu = menu;
    }

}
