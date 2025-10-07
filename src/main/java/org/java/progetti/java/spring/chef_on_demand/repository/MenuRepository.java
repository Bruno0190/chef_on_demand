package org.java.progetti.java.spring.chef_on_demand.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.java.progetti.java.spring.chef_on_demand.model.Menu;
import java.util.List;

public interface MenuRepository extends JpaRepository<Menu, Long> {

    List<Menu> findByNomeContainingIgnoreCase(String nome);

    List<Menu> findByChef_Id(Long chefId);

    List<Menu> findByPrezzoPerPersonaBetween(Double min, Double max);

    List<Menu> findByMaxOspitiOrderByMaxOspitiAsc(Integer maxOspiti);
    List<Menu> findByMinOspitiOrderByMinOspitiDesc(Integer minOspiti);

    List<Menu> findByMaxOspitiOrderByPrezzoPerPersonaAsc(Integer maxOspiti);
    List<Menu> findByMaxOspitiOrderByPrezzoPerPersonaDesc(Integer maxOspiti);

}
