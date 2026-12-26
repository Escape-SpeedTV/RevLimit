package com.revlimit.repository;

//O repository, é responsável por manipular os dados do banco de dados.

import com.revlimit.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> { //Aqui, estamos herdando as operações do banco de dados.

    List<Vehicle> findByMarcaIgnoreCase(String marca); //Retorne uma lista de carros, indique o que está querendo buscar pela a marca, ignora se é maiusculo ou minusculo, e receba a marca que queremos pesquisar.
    List<Vehicle> findByMarcaIgnoreCaseAndModeloIgnoreCase(String marca, String modelo); //De forma resumida, isso meio que faz uma consulta SQL.
    List<Vehicle> findByMarcaIgnoreCaseAndModeloIgnoreCaseAndAno(String marca, String modelo, Integer ano);
}
