package org.java.progetti.java.spring.chef_on_demand.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.java.progetti.java.spring.chef_on_demand.model.Messaggio;
import java.util.List;

public interface MessaggioRepository extends JpaRepository<Messaggio, Long> {

    List<Messaggio> findByChef_IdOrderByDataInvioDesc(Long chefId);
    List<Messaggio> findByChef_cognomeContainingIgnoreCase(String cognome);

    List<Messaggio> findByDestinatarioEmailAndLettoFalse(String email);

    List<Messaggio> findByMittenteEmailOrDestinatarioEmailOrderByDataInvioDesc(String mittente, String destinatario);

}
