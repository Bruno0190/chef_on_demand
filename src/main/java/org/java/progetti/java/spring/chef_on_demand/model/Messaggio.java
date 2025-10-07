package org.java.progetti.java.spring.chef_on_demand.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messaggi")
public class Messaggio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2000)
    @NotBlank(message = "Il messaggio non può essere vuoto")
    private String testo;

    @Column(nullable = false)
    private LocalDateTime dataInvio;

    @Column(nullable = false)
    private boolean letto = false;

    @Column(nullable = false)
    @NotBlank
    private String mittenteNome;

    @Column(nullable = false)
    @Email
    @NotBlank
    private String mittenteEmail;

    @Column(nullable = false)
    @NotBlank
    private String destinatarioNome;

    @Column(nullable = false)
    @Email
    @NotBlank
    private String destinatarioEmail;

    @ManyToOne
    @JoinColumn(name = "chef_id", nullable = false)
    private Chef chef;

    public Messaggio() {}

    
    public Long getId() {
        return id;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    public LocalDateTime getDataInvio() {
        return dataInvio;
    }

    public void setDataInvio(LocalDateTime dataInvio) {
        this.dataInvio = dataInvio;
    }

    public boolean isLetto() {
        return letto;
    }

    public void setLetto(boolean letto) {
        this.letto = letto;
    }

    public String getMittenteNome() {
        return mittenteNome;
    }

    public void setMittenteNome(String mittenteNome) {
        this.mittenteNome = mittenteNome;
    }

    public String getMittenteEmail() {
        return mittenteEmail;
    }

    public void setMittenteEmail(String mittenteEmail) {
        this.mittenteEmail = mittenteEmail;
    }

    public String getDestinatarioNome() {
        return destinatarioNome;
    }

    public void setDestinatarioNome(String destinatarioNome) {
        this.destinatarioNome = destinatarioNome;
    }

    public String getDestinatarioEmail() {
        return destinatarioEmail;
    }

    public void setDestinatarioEmail(String destinatarioEmail) {
        this.destinatarioEmail = destinatarioEmail;
    }
    
    public Chef getChef() {
        return chef;
    }

    public void setChef(Chef chef) {
        this.chef = chef;
    }
    
}