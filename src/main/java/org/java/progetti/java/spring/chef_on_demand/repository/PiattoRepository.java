package org.java.progetti.java.spring.chef_on_demand.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import org.java.progetti.java.spring.chef_on_demand.model.Piatto;

import org.java.progetti.java.spring.chef_on_demand.model.Chef;


public interface PiattoRepository extends JpaRepository<Piatto, Long> {

    List<Piatto> findByNomeContainingIgnoreCase(String nome);
    List<Piatto> findByCategoria(Piatto.Categoria categoria);

    List<Piatto> findByChef(Chef chef);
    List<Piatto> findByChef_Id(Long chefId);
    List<Piatto> findByChef_CognomeContainingIgnoreCase(String cognome);
    List<Piatto> findByOrderByPrezzoAsc();
    List<Piatto> findByOrderByPrezzoDesc();
    List<Piatto> findByOrderByNomeAsc();
    List<Piatto> findByOrderByNomeDesc();
    List<Piatto>findByChef_CognomeContainingIgnoreCaseOrderByPrezzoAsc(String cognome);
    List<Piatto>findByChef_CognomeContainingIgnoreCaseOrderByPrezzoDesc(String cognome);
    List<Piatto> findByCategoriaOrderByPrezzoAsc(Piatto.Categoria categoria);
    List<Piatto> findByCategoriaOrderByPrezzoDesc(Piatto.Categoria categoria);



}
