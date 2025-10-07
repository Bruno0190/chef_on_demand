package org.java.progetti.java.spring.chef_on_demand.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;


@Entity
@Table(name = "chefs")
public class Chef {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 300)
    @NotBlank(message = "Il nome è obbligatorio")
    @Size(max = 300, message = "Il nome non può superare i 300 caratteri")
    private String nome;

    @Column(nullable = false, length = 200)
    @NotBlank(message = "Il cognome è obbligatorio")
    @Size(max = 200, message = "Il cognome non può superare i 200 caratteri")
    private String cognome;

    @Column(nullable = false, length = 500)
    @Size(max = 500, message = "La bio non può superare i 500 caratteri")
    private String bio;

    @Column(nullable = false, length = 1000)
    @Size(max = 1000, message = "La descrizione non può superare i 1000 caratteri")
    private String descrizione;

    @Column(nullable = false)
    @NotBlank
    private String fotoProfilo;

    @Column(nullable = false)
    @ElementCollection
    @NotEmpty
    private List<String> piattiGalleria = new ArrayList<>();

    @Column(nullable = false)
    @NotBlank
    private String prefissoTelefono; // Es: "+39", "+44", scelto da una select

    @Column(nullable = false)
    @NotBlank
    @Pattern(regexp = "^(\\d ?){7,12}$", message = "Il numero di telefono deve contenere solo cifre e spazi (7-12 caratteri)")
    private String telefono;    

    @OneToMany(mappedBy = "chef", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Piatto> piatti = new ArrayList<>();

    @OneToMany(mappedBy = "chef", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Menu> menu;

    @OneToMany(mappedBy = "chef", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Messaggio> messaggi = new ArrayList<>();
    
    public Chef() {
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

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getDescrizione() {
        return descrizione;
    }   

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getFotoProfilo() {
        return fotoProfilo;
    }

    public void setFotoProfilo(String fotoProfilo) {
        this.fotoProfilo = fotoProfilo;
    }

    public List<String> getPiattiGalleria() {
        return piattiGalleria;
    }

    public void setPiattiGalleria(List<String> piattiGalleria) {
        this.piattiGalleria = piattiGalleria;
    }

    public String getPrefissoTelefono() {
        return prefissoTelefono;
    }

    public void setPrefissoTelefono(String prefissoTelefono) {
        this.prefissoTelefono = prefissoTelefono;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Piatto> getPiatti() {
        return piatti;
    }

    public void setPiatti(List<Piatto> piatti) {
        this.piatti = piatti;
    }

    public List<Menu> getMenu() {
        return menu;
    }

    public void setMenu(List<Menu> menu) {
        this.menu = menu;
    }

    public List<Messaggio> getMessaggi() {
        return messaggi;
    }

    public void setMessaggi(List<Messaggio> messaggi) {
        this.messaggi = messaggi;
    }

}
