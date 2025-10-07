package org.java.progetti.java.spring.chef_on_demand.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.java.progetti.java.spring.chef_on_demand.model.Chef;
import java.util.*;

public interface ChefRepository extends JpaRepository<Chef, Long> {

    List<Chef> findAllByChefId(Long chefId);
    Optional<Chef> findByEmail(String email);
    List<Chef> findByCittaIgnoreCase(String citta);
    List<Chef> findByNomeContainingIgnoreCaseOrCognomeContainingIgnoreCase(String nome, String cognome);

    

}
