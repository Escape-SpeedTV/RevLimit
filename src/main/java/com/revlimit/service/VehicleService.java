package com.revlimit.service;

import com.revlimit.dto.VehicleRequest; //Recebe os dados enviados para cadastrar um veículo
import com.revlimit.dto.VehicleResponse; //Devolve os dados do veículo
import com.revlimit.entity.Vehicle; //Cria e manipula as entidades
import com.revlimit.repository.VehicleRepository; //Consulta e salva os veículos no banco
import org.springframework.stereotype.Service; //Identifica essa classe como um serviço Spring
import java.util.List; //Lista de veículos

@Service //informa ao Spring que essa classe é um componente responsável pela lógica de negócio da aplicação.
public class VehicleService {

    private final VehicleRepository repository; //Isso é o meu atributo, que chamei de repository para acessar as operações do banco de dados.

    public VehicleService(VehicleRepository repository){
        this.repository = repository;
    } //O VehicleService precisa do VehicleRepository para conseguir buscar e salvar veículos.

    public List<VehicleResponse> buscar(String marca, String modelo, Integer ano){ //Aqui, eu estou acessando um import, e quando o usuário digitar sua pesquisa, vai aparecer.
        List<Vehicle> veiculos;//Estamos criando uma variável, para guardar os objetos retornados.

        if(marca != null && modelo != null && ano != null){
            veiculos = repository.findByMarcaIgnoreCaseAndModeloIgnoreCaseAndAno(marca, modelo, ano);
        } else if (marca != null && modelo != null) {
            veiculos = repository.findByMarcaIgnoreCaseAndModeloIgnoreCase(marca, modelo);
        } else if (marca != null) {
            veiculos = repository.findByMarcaIgnoreCase(marca);
        } else {
            veiculos = repository.findAll(); //Nesse caso, o programa busca todos os veículos cadastrados.
        }//Cada condição dessa, está falando: Se o usuário escrever tudo que foi pedido, cai no if, se não, cai apenas no if else, se não, cai no if else, se ele não digitar nada, então caia no else.

        return veiculos.stream().map(VehicleResponse::from).toList(); //Stream(): Significa que vamos percorrer os veículos da lista para trabalhar com cada um deles.
        //.map()... Para cada veículo encontrado, transforme ele em um VehicleResponse." E toList, ele reune todos os resultados em uma nova lista
        //Resumindo essa linha: pega os veículos encontrados, transforma cada um em um DTO de resposta e devolve uma lista.
    }

    public VehicleResponse cadastrar(VehicleRequest request){
        Vehicle vehicle = new Vehicle(
                request.marca(),
                request.modelo(),
                request.ano(),
                request.potenciaCv(),
                request.cilindradaCc(),
                request.combustivel(),
                request.motor(),
                request.injectorQuantity()
        );

        Vehicle salvo = repository.save(vehicle);
        return VehicleResponse.from(salvo);
    }
}
