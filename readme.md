# 🩺 Health Quests API

**Arquitetura Orientada a Serviços · RESTful Web Services · Java + Spring Boot**

A **Health Quests API** é um sistema que gerencia *missões de saúde*, progresso diário e regras de geração de desafios.  
O objetivo é demonstrar princípios de **SOA (Service-Oriented Architecture)** aplicados em um serviço REST moderno.

A aplicação foi estruturada em camadas:

- `domain` – entidades JPA
- `repository` – interfaces JPA
- `service` – regra de negócio
- `controller` – rotas REST
- `mapper` – conversão Entity ↔ DTO
- `dto` – contratos de entrada e saída
- `infrastructure.exceptions` – tratamento de erros global (GlobalExceptionHandler)

---

## 📌 Principais Funcionalidades

A API permite CRUD completo para:

| Entidade | Descrição |
|---------|------------|
| **Mission** | Missões de saúde (ex.: beber água, caminhar, exercícios) |
| **UserMission** | Missões atribuídas a usuários |
| **UserProgress** | Progresso do usuário ao longo do tempo |
| **DailyQuestRule** | Regras que determinam quais missões devem ser geradas diariamente |

---

## 🛠️ Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Flyway**
- **Lombok**
- **Docker Compose**

---

## 📦 Requisitos

| Ferramenta | Versão |
|-----------|--------|
| Java | 17 ou superior |
| Maven | 3.9+ |
| Docker | 24+ |
| Docker Compose | 2+ |
| PostgreSQL | via Docker |

---

## ▶️ Como Rodar o Projeto

### 1️⃣ Clonar o repositório

```bash
git clone https://github.com/ThiagoAraujot/HealthQuestAPI.git
cd HealthQuestAPI
```

### 2️⃣ Subir o banco de dados com Docker Compose

```bash
docker-compose up -d
```

Isso iniciará:
- PostgreSQL
- Banco `healthquests`
- Usuário e senha configurados

### 3️⃣ Rodar a aplicação Spring Boot

```bash
mvn spring-boot:run
```

Ou:

```bash
./mvnw spring-boot:run
```

---

## 🎯 Endpoints (API REST v1)

Todos os endpoints utilizam versionamento:

```
/api/v1/
```

### 📘 1. Missions

#### `GET /api/v1/missions`
Retorna todas as missões.

#### `GET /api/v1/missions/{id}`
Retorna uma missão específica.

#### `POST /api/v1/missions`
Cria uma nova missão.

**Exemplo JSON:**
```json
{
  "title": "Beber água",
  "description": "Beber 2 litros de água hoje",
  "points": 10
}
```

#### `PUT /api/v1/missions/{id}`
Atualiza uma missão.

#### `DELETE /api/v1/missions/{id}`
Remove a missão.

---

### 📗 2. User Missions

#### `GET /api/v1/user-missions`
Retorna todas as missões atribuídas aos usuários.

#### `POST /api/v1/user-missions`
```json
{
  "userId": 1,
  "missionId": 5,
  "status": "PENDING"
}
```

#### `PUT /api/v1/user-missions/{id}`
Atualiza.

#### `DELETE /api/v1/user-missions/{id}`
Remove.

---

### 📙 3. User Progress

#### `GET /api/v1/user-progress`
Lista todo o progresso.

#### `POST /api/v1/user-progress`
```json
{
  "userMissionId": 3,
  "progressValue": 80
}
```

---

### 📒 4. Daily Quest Rules

#### `GET /api/v1/daily-rules`
Lista regras diárias.

#### `POST /api/v1/daily-rules`
```json
{
  "ruleName": "Hidratação",
  "minLevel": 1,
  "maxLevel": 10
}
```

---

## 🧰 Tratamento de Erros (GlobalExceptionHandler)

A aplicação retorna respostas estruturadas usando:

```json
{
  "status": 404,
  "message": "Mission not found",
  "timestamp": "2025-02-02T13:28:00",
  "fieldErrors": []
}
```

Suporta:
- **400** – validação
- **404** – recurso não encontrado
- **500** – erro interno

---

## 🗂️ Estrutura de Pastas

```
src/main/java/com/yourapp/
├── controller/
│   ├── MissionController.java
│   ├── UserMissionController.java
│   ├── UserProgressController.java
│   └── DailyQuestRuleController.java
│
├── domain/
│   ├── mission/
│   ├── userMission/
│   ├── userProgress/
│   └── dailQuestGenerationRule/
│
├── dto/
│   ├── mission/
│   ├── usermission/
│   ├── userprogress/
│   ├── dailyquestrule/
│   └── error/
│
├── mapper/
│   ├── MissionMapper.java
│   ├── UserMissionMapper.java
│   ├── UserProgressMapper.java
│   └── DailyQuestRuleMapper.java
│
├── repository/
│   ├── MissionRepository.java
│   ├── UserMissionRepository.java
│   ├── UserProgressRepository.java
│   └── DailyQuestRuleRepository.java
│
├── service/
│   ├── MissionService.java
│   ├── UserMissionService.java
│   ├── UserProgressService.java
│   └── DailyQuestRuleService.java
│
└── infrastructure/
    └── exceptions/
        ├── GlobalExceptionHandler.java
        ├── MissionNotFoundException.java
        ├── UserMissionNotFoundException.java
        ├── UserProgressNotFoundException.java
        └── DailyQuestRuleNotFoundException.java
```

---

## 🗃️ Migrations Flyway

### `V1__INIT.sql`
Cria todas as tabelas:
- `missions`
- `user_missions`
- `user_progress`
- `daily_quest_rules`

### `V2__SEED.sql`
Insere dados iniciais.

---

## 👥 Contribuidores

Este projeto foi desenvolvido por:

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/thiagoAraujot">
        <img src="https://github.com/thiagoAraujot.png" width="100px;" alt="Contribuidor 1"/><br>
        <sub><b>Thiago Araujo - RM553477</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/Victor-Otsuga">
        <img src="https://github.com/Victor-Otsuga.png" width="100px;" alt="Contribuidor 2"/><br>
        <sub><b>Victor Augusto - RM553518</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/Vikcarvalhos">
        <img src="https://github.com/Vikcarvalhos.png" width="100px;" alt="Contribuidor 3"/><br>
        <sub><b>João Viktor - RM552613</b></sub>
      </a>
    </td>
  </tr>
  <tr>
    <td align="center">
      <a href="https://github.com/dianainocencio">
        <img src="https://github.com/dianainocencio.png" width="100px;" alt="Contribuidor 4"/><br>
        <sub><b>Diana Letícia - RM553562</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/vitordmoura">
        <img src="https://github.com/vitordmoura.png" width="100px;" alt="Contribuidor 5"/><br>
        <sub><b>Vitor Moura - RM553806</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/lucas-reis-diniz">
        <img src="https://github.com/lucas-reis-diniz.png" width="100px;" alt="Contribuidor 6"/><br>
        <sub><b>Lucas Reis - RM552838</b></sub>
      </a>
    </td>
  </tr>
</table>

---