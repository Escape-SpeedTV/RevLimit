package com.revlimit.config;

import com.revlimit.entity.Vehicle;
import com.revlimit.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner; //permite executar um código quando a aplicação inicia.
import org.springframework.context.annotation.Bean; //permite registrar um objeto ou componente na estrutura do Spring.
import org.springframework.context.annotation.Configuration; //indica que essa classe contém configurações do Spring.

import java.util.List;

@Configuration //Essa classe possui configurações que precisa ser considerada antes de iniciar uma aplicação.
public class DataLoader {

    @Bean //Diz ao Spring para registrar o objeto retornado por esse metodo no contexto da aplicação.
    CommandLineRunner carregarDados(VehicleRepository repository){ //CommandLineRunner: É uma interface do Spring Boot que permite executar uma tarefa durante a inicialização da aplicação.
        return args -> {
            if(repository.count() > 0){ //Aqui, eu estou contando quantos registros tem na minha tabela.
                System.out.println("Banco de dados já tem veículos, pulando carga inicial.");
                return;
            }

            List<Vehicle> veiculos = List.of(
                    new Vehicle("Honda", "Fit 1.5 EXL", 2011, 115, 1496, "ETANOL", "L15A - i-VTEC", 4),
                    new Vehicle("Honda", "Civic 2.0 Si", 2010, 192, 1998, "GASOLINA", "K20Z3", 4),
                    new Vehicle("Volkswagen", "Golf GTI", 2014, 220, 1984, "GASOLINA", "EA888", 4),
                    new Vehicle("Chevrolet", "Camaro SS", 2016, 453, 6162, "GASOLINA", "LT1 V8", 8),
                    new Vehicle("Toyota", "Supra MK4", 1998, 326, 2997, "GASOLINA", "2JZ-GTE", 6),
                    new Vehicle("BMW", "M3 E46", 2004, 343, 3246, "GASOLINA", "S54B32", 6)
            );

            repository.saveAll(veiculos);
            System.out.println("Carga inicial: " + veiculos.size() + " veiculos cadastrados.");
        };
    }
}
