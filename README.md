# Codexis Backend API

Sistema de visão computacional para segurança ocupacional industrial do **Grupo Codexis**.
Detecta trabalhadores e EPIs (capacete, colete, máscara, óculos) em tempo real via modelo de ML.
Este backend registra câmeras cadastradas, detecções geradas e alertas de não-conformidade.

---

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- H2 Database (arquivo local)
- Lombok

---

## Entidades

### Camera
| Campo        | Tipo    | Restrição          |
|--------------|---------|--------------------|
| id           | Long    | PK, auto-increment |
| nome         | String  | NOT NULL           |
| localizacao  | String  | NOT NULL           |
| ativa        | Boolean |                    |

### DeteccaoEPI
| Campo      | Tipo          | Restrição          |
|------------|---------------|--------------------|
| id         | Long          | PK, auto-increment |
| camera     | Camera        | FK → cameras(id)   |
| tipoEPI    | String        |                    |
| detectado  | Boolean       |                    |
| confianca  | Double        |                    |
| timestamp  | LocalDateTime | NOT NULL           |
| zonaRisco  | String        |                    |

### Alerta
| Campo      | Tipo          | Restrição          |
|------------|---------------|--------------------|
| id         | Long          | PK, auto-increment |
| camera     | Camera        | FK → cameras(id)   |
| descricao  | String        | NOT NULL           |
| tipoAlerta | String        |                    |
| resolvido  | Boolean       |                    |
| timestamp  | LocalDateTime | NOT NULL           |

---

## Endpoints

### Cameras — `/cameras`
| Método | URL           | Descrição                   |
|--------|---------------|-----------------------------|
| POST   | /cameras      | Cadastra uma nova câmera    |
| GET    | /cameras      | Lista todas as câmeras      |
| GET    | /cameras/{id} | Busca câmera por ID         |
| PUT    | /cameras/{id} | Atualiza dados da câmera    |
| DELETE | /cameras/{id} | Remove a câmera             |

### Detecções de EPI — `/deteccoes`
| Método | URL             | Descrição                      |
|--------|-----------------|--------------------------------|
| POST   | /deteccoes      | Registra nova detecção de EPI  |
| GET    | /deteccoes      | Lista todas as detecções       |
| GET    | /deteccoes/{id} | Busca detecção por ID          |
| PUT    | /deteccoes/{id} | Atualiza detecção              |
| DELETE | /deteccoes/{id} | Remove detecção                |

### Alertas — `/alertas`
| Método | URL           | Descrição                   |
|--------|---------------|-----------------------------|
| POST   | /alertas      | Registra novo alerta        |
| GET    | /alertas      | Lista todos os alertas      |
| GET    | /alertas/{id} | Busca alerta por ID         |
| PUT    | /alertas/{id} | Atualiza alerta             |
| DELETE | /alertas/{id} | Remove alerta               |

---

## Como rodar o projeto

### Pré-requisitos
- Java 17 instalado
- Maven instalado (ou usar o wrapper `./mvnw`)

### Passos

```bash
# 1. Clone ou acesse a pasta do projeto
cd backend_codexis

# 2. Compile e execute
mvn spring-boot:run

# Ou, usando o Maven Wrapper:
./mvnw spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

---

## H2 Console

Acesse o banco de dados em tempo real pelo navegador:

- **URL:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:file:./data/codexis`
- **Usuário:** `sa`
- **Senha:** *(deixar em branco)*

---

## Exemplos de JSON para Postman

### POST /cameras
```json
{
  "nome": "Camera-Linha-01",
  "localizacao": "Setor de Montagem - Bloco A",
  "ativa": true
}
```

### PUT /cameras/1
```json
{
  "nome": "Camera-Linha-01-Atualizada",
  "localizacao": "Setor de Montagem - Bloco B",
  "ativa": false
}
```

---

### POST /deteccoes
```json
{
  "camera": { "id": 1 },
  "tipoEPI": "capacete",
  "detectado": false,
  "confianca": 0.97,
  "timestamp": "2026-05-17T10:30:00",
  "zonaRisco": "ZONA_CRITICA"
}
```

### PUT /deteccoes/1
```json
{
  "camera": { "id": 1 },
  "tipoEPI": "colete",
  "detectado": true,
  "confianca": 0.85,
  "timestamp": "2026-05-17T11:00:00",
  "zonaRisco": "ZONA_MEDIA"
}
```

---

### POST /alertas
```json
{
  "camera": { "id": 1 },
  "descricao": "Trabalhador identificado sem capacete na zona de risco",
  "tipoAlerta": "SEM_CAPACETE",
  "resolvido": false,
  "timestamp": "2026-05-17T10:31:00"
}
```

### PUT /alertas/1
```json
{
  "camera": { "id": 1 },
  "descricao": "Trabalhador identificado sem capacete na zona de risco",
  "tipoAlerta": "SEM_CAPACETE",
  "resolvido": true,
  "timestamp": "2026-05-17T10:31:00"
}
```

---

## Tipos de EPI suportados
- `capacete`
- `colete`
- `mascara`
- `oculos`

## Tipos de Alerta suportados
- `SEM_CAPACETE`
- `SEM_COLETE`
- `SEM_MASCARA`
- `SEM_OCULOS`
- `INVASAO_ZONA`

---
## Testes
### Criando câmera:
![img_2.png](img_2.png)

### Criando uma detecção (usando id da cãmera):
![img.png](img.png)

---
## Estrutura do Projeto

```
src/main/java/com/fiap/ec/backend_codexis/
├── controller/
│   ├── CameraController.java
│   ├── DeteccaoEPIController.java
│   └── AlertaController.java
├── service/
│   ├── CameraService.java
│   ├── DeteccaoEPIService.java
│   └── AlertaService.java
├── repository/
│   ├── CameraRepository.java
│   ├── DeteccaoEPIRepository.java
│   └── AlertaRepository.java
├── model/
│   ├── Camera.java
│   ├── DeteccaoEPI.java
│   └── Alerta.java
└── BackendCodexisApplication.java
```

---

*Projeto desenvolvido para a disciplina de Software Engineering & Backend na FIAP — Grupo Codexis.*
