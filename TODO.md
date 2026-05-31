# Documentação do Projeto CodeBar

## Autor

**Gustavo da Silva Ferraz**

---

# Sobre o Projeto

O projeto **CodeBar** foi desenvolvido como trabalho acadêmico com o objetivo de criar um sistema web para gerenciamento de usuários e pedidos.

O sistema permite:

* Cadastro de usuários
* Listagem de usuários
* Edição de usuários
* Exclusão de usuários
* Cadastro de pedidos
* Listagem de pedidos
* Atualização de pedidos
* Exclusão de pedidos
* Relacionamento entre usuários e pedidos

O foco principal do projeto foi desenvolver um backend funcional utilizando Java com Spring Boot e banco de dados relacional.

---

# Tecnologias Utilizadas

## Backend

* Java
* Spring Boot
* Spring MVC
* Spring Data JPA
* Hibernate

## Banco de Dados

* PostgreSQL

## Frontend

* HTML
* CSS
* JavaScript
* Thymeleaf

---

# Estrutura do Projeto

O projeto foi dividido em camadas para facilitar a organização e manutenção do código.

## Entity

Responsável pelas entidades do banco de dados.

Exemplos:

* Usuario
* Pedido

As entidades representam as tabelas do banco.

---

## Controller

Responsável por receber as requisições do usuário.

Exemplos:

* UsuarioController
* PedidoController

Os controllers controlam as rotas da aplicação.

---

## Service

Responsável pelas regras de negócio.

Exemplos:

* UsuarioService
* PedidoService

Nessa camada ficam:

* validações
* regras do sistema
* tratamento de dados

---

## Repository

Responsável pela comunicação com o banco de dados.

Exemplos:

* UsuarioRepository
* PedidoRepository

Os repositories utilizam Spring Data JPA para realizar operações como:

* salvar
* atualizar
* excluir
* buscar dados

---

# Funcionamento do Sistema

## Cadastro de Usuários

O usuário pode cadastrar:

* CPF
* Email
* Senha

Os dados são validados antes de serem salvos no banco.

---

## Cadastro de Pedidos

Cada pedido possui:

* Status
* Valor total
* Data de criação
* Usuário relacionado

O sistema faz o relacionamento entre pedido e usuário utilizando chave estrangeira.

---

# Relacionamento Entre Entidades

O sistema utiliza relacionamento:

## ManyToOne

Isso significa que:

* Um usuário pode possuir vários pedidos
* Um pedido pertence a apenas um usuário

---

# Banco de Dados

Foram utilizadas tabelas:

## usuarios

Campos:

* id
* cpf
* email
* senha

## pedidos

Campos:

* id
* status
* total
* criado_em
* usuario_id

---

# Objetivo do Projeto

O principal objetivo do projeto foi aplicar conhecimentos de:

* Programação orientada a objetos
* Desenvolvimento backend
* CRUD completo
* Integração com banco de dados
* Arquitetura MVC
* Spring Boot
* JPA/Hibernate

---

# Conclusão

O projeto CodeBar permitiu desenvolver conhecimentos práticos em desenvolvimento web backend utilizando Java e Spring Boot.

Durante o desenvolvimento foram aplicados conceitos importantes de organização de código, persistência de dados, arquitetura MVC e integração entre frontend e backend.

O sistema ficou funcional e preparado para futuras melhorias.

---

# Autor

**Gustavo da Silva Ferraz**

Projeto desenvolvido para fins acadêmicos.
