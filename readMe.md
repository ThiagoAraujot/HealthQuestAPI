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

## 📌 **Principais Funcionalidades**

A API permite CRUD completo para:

| Entidade | Descrição |
|---------|------------|
| **Mission** | Missões de saúde (ex.: beber água, caminhar, exercícios) |
| **UserMission** | Missões atribuídas a usuários |
| **UserProgress** | Progresso do usuário ao longo do tempo |
| **DailyQuestRule** | Regras que determinam quais missões devem ser geradas diariamente |

---

## 🛠️ **Tecnologias utilizadas**

- **Java 17+**
- **Spring Boot 3**
- **Spring Web**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Flyway**
- **Lombok**
- **Docker Compose**

---

## 📦 **Requisitos**

| Ferramenta | Versão |
|-----------|--------|
| Java | 17 ou superior |
| Maven | 3.9+ |
| Docker | 24+ |
| Docker Compose | 2+ |
| PostgreSQL | via Docker |

---

# ▶️ **Como rodar o projeto**

---

## 1️⃣ **Clonar o repositório**

```bash
git clone https://github.com/SEU-USUARIO/health-quests-api.git
cd health-quests-api
```
## 2️⃣ **Subir o banco de dados com Docker Compose**

```bash
docker-compose up -d