# Bus System Management

Bus System Management é uma aplicação desktop desenvolvida em Java (Swing) para a gestão de operações de um sistema de transporte rodoviário.

O projeto foi construído seguindo a arquitetura MVC (Model–View–Controller), com integração a um banco de dados relacional utilizando JDBC.

## Funcionalidades

- Cadastro, edição e remoção de viagens
- Gestão de bagagens associadas a passageiros
- Gestão de passageiros, motoristas e mecânicos
- Gestão de transportadoras
- Visualização de dados em tabelas dinâmicas (JTable)
- Atualização dos dados em tempo real sem reiniciar a aplicação

## Tecnologias Utilizadas

- Java
- Java Swing
- JDBC
- MySQL
- Padrão DAO
- Arquitetura MVC

## Estrutura do Projeto

- `VIEW` – Interfaces gráficas do sistema
- `CONTROLLER` – Lógica de controle e regras de negócio
- `MODEL`
  - `DAO` – Acesso ao banco de dados
  - `negocio` – Classes de domínio

## Objetivo

Este projeto tem como objetivo demonstrar conhecimentos em desenvolvimento de aplicações desktop em Java, integração com banco de dados e aplicação de boas práticas de arquitetura de software.

## Autor

Kayron Cassamo
