# Inter Task Manager

Aplicação para gerenciamento de tarefas desenvolvida como solução para o desafio técnico de Desenvolvedor(a) Java Sênior.

O projeto foi construído com foco em qualidade de código, separação arquitetural, desacoplamento e facilidade de evolução.

---

# Objetivo

Disponibilizar uma API de gerenciamento de tarefas contendo operações de:

* Criar tarefa
* Listar tarefas
* Atualizar tarefa
* Remover tarefa

Cada tarefa possui:

* ID
* Título
* Descrição
* Status
* Data de criação

Status disponíveis:

* PENDENTE
* EM_ANDAMENTO
* CONCLUIDO

---

# Stack Tecnológica

Backend:

* Java 17
* Spring Boot

Frontend:

* React
* TypeScript
* Vite

Persistência:

* PostgreSQL
* Flyway

Infraestrutura:

* Docker
* Docker Compose

Qualidade:

* JUnit
* GitHub Actions

---

# Arquitetura

O projeto foi organizado utilizando arquitetura em camadas.

```text
API
↓
Application
↓
Domain
↓
Infrastructure
```

## Responsabilidades

### API

Recebimento das requisições HTTP e construção das respostas.

### Application

Orquestração dos casos de uso.

### Domain

Regras de negócio e entidades.

### Infrastructure

Persistência, configurações e integrações.

---

# Arquitetura Orientada a Eventos

Foi implementado um fluxo orientado a eventos.

Ao criar ou atualizar tarefas, eventos internos são emitidos e processados por componentes desacoplados.

Para o escopo do desafio foi utilizada abordagem simplificada utilizando eventos internos da aplicação, mantendo possibilidade futura de evolução para mensageria externa.

---

# Funcionalidades Implementadas

Backend:

* CRUD completo de tarefas
* Healthcheck
* Tratamento de exceções
* Logs
* Persistência relacional
* Migrations automáticas

Frontend:

* Listagem de tarefas
* Criação de tarefas

Infraestrutura:

* Docker
* Pipeline CI

---

# Estrutura do Projeto

```text
inter-task-manager/

backend/
frontend/
docker/
docs/

README.md
```

---

# Como Executar

## Backend

```bash
cd backend
./mvnw spring-boot:run
```

---

## Frontend

```bash
cd frontend

npm install

npm run dev
```

---

## Docker

```bash
docker compose up -d
```

---

# Endpoint de Healthcheck

```text
GET /health
```

Resposta esperada:

```json
{
  "status": "UP"
}
```

---

# Testes

Executar:

```bash
./mvnw test
```

---

# Pipeline

Pipeline configurada para:

* Build
* Execução de testes

Local:

```text
.github/workflows/build.yml
```

---

# Decisões Técnicas

Foram priorizados:

* baixo acoplamento
* legibilidade
* organização arquitetural
* simplicidade operacional
* facilidade de evolução

Itens deliberadamente simplificados:

* autenticação
* observabilidade avançada
* mensageria distribuída

---

# Evoluções Futuras

* Kafka
* OpenTelemetry
* testes de integração
* observabilidade
* deploy automatizado

---

# Uso de Inteligência Artificial

Ferramentas de Inteligência Artificial foram utilizadas apenas como apoio pontual para consulta e esclarecimento de dúvidas técnicas.

A definição da arquitetura, modelagem da solução, organização do projeto, implementação, tomada de decisões técnicas, ajustes de código e consolidação da entrega foram conduzidas e validadas manualmente.

A utilização da IA teve caráter assistivo e não substituiu o processo de engenharia, desenvolvimento e revisão da solução.


---

Projeto desenvolvido pela Arquiteta de Sistemas - Nívea Ribeiro, para fins de avaliação técnica.
