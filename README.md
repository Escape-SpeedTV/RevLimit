# RevLimit

**Automotive Performance Calculator**

O RevLimit é uma plataforma voltada para preparadores, mecânicos e entusiastas automotivos, desenvolvida para auxiliar em cálculos e estimativas utilizados na preparação de motores.

O objetivo é centralizar ferramentas de dimensionamento, conversão de medidas e estimativas de desempenho em um único sistema, facilitando a análise de projetos aspirados, turboalimentados e supercharged.

> Projeto em desenvolvimento. As funcionalidades serão implementadas gradualmente.

---

## Objetivos do projeto

Durante a preparação de um motor, diversos cálculos são necessários para dimensionar componentes e avaliar a capacidade de um conjunto.

Entre as dúvidas mais comuns estão:

- Qual vazão de bico injetor é necessária para determinada potência?
- Quantos cc/min meus injetores precisam fornecer?
- Quantos lb/hr são necessários?
- Qual a potência estimada do conjunto de injeção?
- O sistema de alimentação suporta a potência desejada?

O RevLimit pretende centralizar essas operações, reduzindo a necessidade de cálculos manuais e consultas em ferramentas separadas.

## Funcionalidades planejadas

### 1. Calculadora de bicos injetores

Dimensionamento estimado da vazão necessária dos injetores de acordo com as características do projeto.

**Entradas:**
- Potência desejada ou aferida em dinamômetro.
- Quantidade de bicos injetores.
- Tipo de motor:
  - Aspirado.
  - Turboalimentado.
  - Supercharged.
- Tipo de combustível:
  - Gasolina.
  - Etanol.
  - Metanol.
- Duty Cycle:
  - 80% (recomendado como referência inicial).
  - 90%.
  - 100%.

**Resultados:**
- Vazão necessária em lb/hr.
- Vazão necessária em cc/min.

### 2. Consulta de vazão original

Consulta de especificações de injetores por meio de duas possibilidades:

**Por veículo:**
- Marca.
- Modelo.
- Versão.
- Ano.

**Por código do injetor:**
- Código de identificação do fabricante.

**Resultados:**
- Vazão original em lb/hr.
- Vazão original em cc/min.
- Identificação do componente.

### 3. Estimativa de potência

Estimativa da capacidade de potência de um conjunto de alimentação.

**Entradas:**
- Quantidade de injetores.
- Vazão individual dos injetores.
- Tipo de combustível.
- Tipo de motor.
- Pressão de turbo (opcional).
- Cilindrada (opcional).
- Cabeçote preparado (opcional).

**Resultado:**
- Potência estimada do conjunto.

*Os resultados serão apresentados como estimativas teóricas, não substituindo medições em dinamômetro ou avaliações técnicas.*

### 4. Conversor de medidas

Conversões de unidades utilizadas no universo automotivo:

| Conversão | Operação |
|---|---|
| lb/hr → cc/min | Vazão |
| cc/min → lb/hr | Vazão |
| PSI → BAR | Pressão |
| BAR → PSI | Pressão |
| HP → CV | Potência |
| CV → HP | Potência |

*As conversões de vazão deverão considerar as propriedades do combustível utilizado.*

## Tecnologias

### Back-end
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven

### Banco de dados
- MySQL

### Front-end
- HTML5
- CSS3
- JavaScript

### Recursos e integrações
- REST API
- Fetch API
- JSON
- API automotiva externa (planejada)

## Arquitetura e desenvolvimento

O projeto será desenvolvido inicialmente como uma aplicação integrada utilizando Spring Boot.

A estrutura será organizada para separar responsabilidades, facilitar a manutenção e permitir futuras expansões.

Entre os objetivos técnicos estão:

- Desenvolvimento de uma API REST própria.
- Persistência de dados utilizando MySQL.
- Implementação de regras de negócio no back-end.
- Validação de entradas e tratamento de exceções.
- Integração entre front-end e back-end.
- Consumo de APIs externas.
- Versionamento e documentação do código.

## Roadmap

- [ ] Configuração inicial do projeto Spring Boot.
- [ ] Configuração da conexão com MySQL.
- [ ] Modelagem inicial do banco de dados.
- [ ] Desenvolvimento da API REST.
- [ ] Implementação da calculadora de bicos injetores.
- [ ] Implementação do conversor de medidas.
- [ ] Desenvolvimento da estimativa de potência.
- [ ] Desenvolvimento da consulta de vazão original.
- [ ] Integração com API automotiva.
- [ ] Desenvolvimento da interface.
- [ ] Testes e validação dos cálculos.
- [ ] Documentação da API.
- [ ] Estudo de integração futura com FiveM.

## Possibilidades futuras

Uma das possibilidades de expansão do RevLimit é a integração com servidores de GTA V Roleplay utilizando FiveM.

A proposta é permitir que informações de veículos e resultados de dinamômetro sejam enviados automaticamente ao sistema, possibilitando a geração de estimativas e relatórios com base nos dados recebidos.

Essa integração será estudada em uma etapa posterior, após a implementação e validação da plataforma principal.

---

## Aviso

O RevLimit é uma ferramenta de apoio técnico e educacional. Seus resultados representam estimativas baseadas nos parâmetros informados e nas premissas adotadas pelos cálculos.

A ferramenta não substitui testes em dinamômetro, especificações dos fabricantes ou avaliação de profissionais qualificados.

---

**RevLimit — Engineering Performance.**
