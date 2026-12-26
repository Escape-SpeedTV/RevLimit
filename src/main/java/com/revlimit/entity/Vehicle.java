package com.revlimit.entity;

import jakarta.persistence.*;

@Entity //Entidade persistente.
@Table(name = "vehicle") //Aqui, estou definindo o nome da tabela.
public class Vehicle {

    @Id //Aqui, eu estou definindo o ID como chave primária.
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Aqui, estou gerando os iD de forma automática
    private Long id;

    @Column(nullable = false, length = 50) //Coluna do banco de dados. Não pode ser nula, e aceita no máxmo 50 caracteres.
    private String marca;

    @Column(nullable = false, length = 100)
    private String modelo;

    @Column(nullable = false)
    private Integer ano;

    @Column(name = "potencia_cv", nullable = false) //No do banco de dados
    private Integer potenciaCv; //Nome em java.

    @Column(name = "cilindrada_cc", nullable = false)
    private Integer cilindradaCc;

    @Column(nullable = false, length = 30)
    private String combustivel;

    @Column(name = "motor", length = 100)
    private String motor;

    @Column(name = "injector_quantity", nullable = false)
    private Integer injectorQuantity;

    public Vehicle(){} //Aqui, eu estou preenchendo as informações vinda do banco de dados, sem ele, meio que o programa não iria funcionar como deveria.

    public Vehicle(String marca, String modelo, Integer ano, Integer potenciaCv, Integer cilindradaCc, String combustivel, String motor, Integer injectorQuantity){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.potenciaCv = potenciaCv;
        this.cilindradaCc = cilindradaCc;
        this.combustivel = combustivel;
        this.motor = motor;
        this.injectorQuantity = injectorQuantity;
    } //Aqui, é para preencher cada campo individualmente. Sem esse construtor, esse código ele ficaria mais grande.

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public Integer getPotenciaCv() { return potenciaCv; }
    public void setPotenciaCv(Integer potenciaCv) { this.potenciaCv = potenciaCv; }

    public Integer getCilindradaCc() { return cilindradaCc; }
    public void setCilindradaCc(Integer cilindradaCc) { this.cilindradaCc = cilindradaCc; }

    public String getCombustivel() { return combustivel; }
    public void setCombustivel(String combustivel) { this.combustivel = combustivel; }

    public String getMotor() { return motor; }
    public void setMotor(String motor) { this.motor = motor; }

    public Integer getInjectorQuantity() { return injectorQuantity; }
    public void setInjectorQuantity(Integer injectorQuantity) { this.injectorQuantity = injectorQuantity; }
}

//Não usamos record aqui, pois ele não é adequado para representar uma entidade JPA Tradicional.
//Ao usar o record, eu não consegueria alterar algo, pois ele é imutavel.S
