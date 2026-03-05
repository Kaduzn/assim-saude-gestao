Sistema de Gestão - Assim Saúde

Projeto desenvolvido para o cadastro e gerenciamento de Cargos e Funcionários. 

Tecnologias Utilizadas
- Backend: Java 17 (ou superior) com Spring Boot e Spring Data JPA (rodando na porta 8080).
- Banco de Dados: MySQL.
- Frontend: HTML, CSS e JavaScript.

Pré-requisitos
Antes de começar, certifique-se de ter instalado em sua máquina:
- Java 17 ou superior (JDK)
- MySQL Server

Como rodar o projeto

O projeto está dividido em duas partes: o Back-end (Java) e o Front-end (HTML).

1. Configurando o Banco de Dados (MySQL)
Antes de ligar o Java, é preciso criar o banco de dados localmente.
   1. Abra o seu MySQL (pelo Workbench, DBeaver ou terminal).
   2. Execute o comando para criar o banco:
   CREATE DATABASE assim_saude_db;
   3. Dentro da pasta backend, entre em aplication.proprieties e verifique se o usuário e a senha estão iguais com o cadastrado no MySql.

(Nota: O Spring Data JPA está configurado para criar as tabelas automaticamente quando o sistema iniciar).

2. Rodando o Backend
   1. Abra o terminal e entre na pasta backend.
   2. Execute o comando do Maven para iniciar o projeto:
      - ./mvnw spring-boot:run
   3. Aguarde o Spring Boot iniciar. Ele vai avisar no terminal quando estiver rodando na porta localhost:8080.

3. Rodando o Frontend
   1. Vá até a pasta frontend.
   2. Dê um clique duplo no arquivo index.html.
   3. Ele vai abrir direto no seu navegador padrão.

Funcionalidades
- Cadastro, edição, exclusão e listagem de Cargos.
- Cadastro, edição, exclusão e listagem de Funcionários.
- Tela de Relatório.