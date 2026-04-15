# Job Board API

API REST d'un site d'offres d'emploi construite avec Spring Boot, suivant une architecture hexagonale (Ports & Adapters) et développée en TDD.

---

## Stack technique

| Catégorie | Technologie |
|-----------|-------------|
| Framework | Spring Boot 4.0.5 |
| Language | Java 25 |
| ORM | Spring Data JPA / Hibernate |
| Base de données | PostgreSQL |
| Sécurité | Spring Security + JWT (HS512) + BCrypt |
| Documentation | Swagger / OpenAPI 3 (springdoc) |
| Tests | JUnit 5, AssertJ, Testcontainers |
| Build | Gradle 9.4.1 |

---

## Lancer le projet

### Prérequis

- Java 25
- Docker & Docker Compose

### Démarrage

```bash
# 1. Démarrer la base de données PostgreSQL
make up

# 2. Lancer l'application
./gradlew bootRun
```

| Point d'accès | URL |
|---------------|-----|
| API | http://localhost:9000 |
| Swagger UI | http://localhost:9000/swagger-ui.html |
| OpenAPI JSON | http://localhost:9000/v3/api-docs |

### Commandes utiles

```bash
make up       # Démarre PostgreSQL (Docker)
make down     # Arrête PostgreSQL
make reset    # Recrée la base (supprime les données)
make test     # Lance tous les tests
```

---

## Configuration

Variables d'environnement (valeurs par défaut dans `application.properties`) :

| Variable | Défaut | Description |
|----------|--------|-------------|
| `SERVER_PORT` | `9000` | Port du serveur |
| `DB_URL` | `jdbc:postgresql://localhost:5465/postgres` | URL de la base |
| `DB_USER` | `postgres` | Utilisateur PostgreSQL |
| `DB_PASS` | `postgres` | Mot de passe PostgreSQL |
| `SECRET_KEY` | *(voir properties)* | Clé secrète JWT (HS512, min 512 bits) |
| `EXPIRATION_TIME` | `900000` | Durée access token (15 min, en ms) |
| `REFRESH_TOKEN_EXPIRATION` | `604800000` | Durée refresh token (7 jours, en ms) |

---

## API

### Authentification

| Méthode | Route | Auth | Status | Description |
|---------|-------|------|--------|-------------|
| POST | `/auth/register` | Non | 201 | Créer un compte |
| POST | `/auth/login` | Non | 200 | Se connecter |
| POST | `/auth/refresh` | Non | 200 | Rafraîchir l'access token |
| POST | `/auth/logout` | Non | 204 | Se déconnecter |

**Login — réponse :**
```json
{
  "token": "eyJ...",
  "refreshToken": "550e8400-e29b-...",
  "message": "Connexion réussie avec succès !"
}
```

**Refresh — corps :**
```json
{ "refreshToken": "550e8400-e29b-..." }
```

---

### Offres d'emploi

| Méthode | Route | Auth | Status | Description |
|---------|-------|------|--------|-------------|
| POST | `/jobs` | Oui | 201 | Publier une offre |
| GET | `/jobs` | Non | 200 | Lister les offres (pagination + filtres) |
| GET | `/jobs/{id}` | Non | 200 | Récupérer une offre |
| PATCH | `/jobs/{id}/close` | Oui | 204 | Clôturer une offre |

**Filtres disponibles sur `GET /jobs` :**

| Paramètre | Type | Description |
|-----------|------|-------------|
| `page` | int (défaut 0) | Numéro de page |
| `size` | int (défaut 10) | Éléments par page |
| `contractType` | `FULL_TIME` \| `PART_TIME` \| `FREELANCE` | Type de contrat |
| `location` | String | Lieu (insensible à la casse) |
| `minSalary` | Integer | Salaire minimum |
| `status` | `OPEN` \| `CLOSED` | Statut de l'offre |

---

### Candidatures

| Méthode | Route | Auth | Status | Description |
|---------|-------|------|--------|-------------|
| POST | `/jobs/{jobId}/applications` | Non | 201 | Postuler à une offre |
| GET | `/jobs/{jobId}/applications` | Oui | 200 | Candidatures d'une offre (pagination + filtres) |
| GET | `/jobs/applications` | Oui | 200 | Toutes les candidatures |
| GET | `/jobs/applications/{id}` | Oui | 200 | Récupérer une candidature |
| PATCH | `/jobs/applications/{id}` | Oui | 200 | Accepter ou refuser une candidature |

**Filtres disponibles sur `GET /jobs/{jobId}/applications` :**

| Paramètre | Type | Description |
|-----------|------|-------------|
| `page` | int (défaut 0) | Numéro de page |
| `size` | int (défaut 10) | Éléments par page |
| `status` | `PENDING` \| `ACCEPTED` \| `REJECTED` | Statut de la candidature |

**Format de réponse paginée :**
```json
{
  "content": [...],
  "page": 0,
  "size": 10,
  "totalElements": 42,
  "totalPages": 5
}
```

---

### Codes HTTP

| Code | Situation |
|------|-----------|
| `201 Created` | Création réussie |
| `200 OK` | Succès avec contenu |
| `204 No Content` | Succès sans contenu (close, logout) |
| `400 Bad Request` | Données invalides (champ vide, format email…) |
| `401 Unauthorized` | Non authentifié |
| `404 Not Found` | Ressource introuvable |
| `409 Conflict` | Règle métier violée (doublon, statut invalide…) |

---

## Modèle de données

### Job

| Champ | Type | Contrainte |
|-------|------|------------|
| `id` | String (UUID) | Généré |
| `title` | String | Obligatoire, non vide |
| `company` | String | Obligatoire, non vide |
| `location` | String | Obligatoire, non vide |
| `salary` | Integer | Obligatoire |
| `contractType` | `ContractType` | Obligatoire |
| `status` | `JobStatus` | Obligatoire |

### Application

| Champ | Type | Contrainte |
|-------|------|------------|
| `id` | String (UUID) | Généré |
| `jobId` | String | Référence vers un Job |
| `candidateName` | String | Obligatoire, non vide |
| `candidateEmail` | String | Obligatoire, format email |
| `status` | `ApplicationStatus` | Défaut : `PENDING` |

---

## Règles métier

1. **Titre unique par entreprise** — `(title + company)` doit être unique → 409
2. **Offre fermée** — impossible de postuler à une offre `CLOSED` → 409
3. **Candidature unique** — un même email ne peut postuler qu'une fois par offre → 409
4. **Statut PENDING obligatoire** — seules les candidatures `PENDING` peuvent être acceptées ou refusées → 409
5. **Clôture unique** — une offre déjà `CLOSED` ne peut pas être clôturée à nouveau → 409

---

## Architecture

Le projet suit une **architecture hexagonale** (Ports & Adapters) :

```
src/main/java/job_board/job_board/
│
├── auth/                          # Module authentification
│   ├── domain/                    # Entités : User, RefreshToken
│   ├── application/
│   │   ├── ports/                 # Interfaces : UserRepository, RefreshTokenRepository, PasswordHasher, JwtService
│   │   └── usecases/              # Register, Login, RefreshAccessToken, Logout
│   └── infrastructure/
│       ├── persistence/           # SQLUserRepository, SQLRefreshTokenRepository, InMemory*
│       ├── spring/                # SecurityConfiguration, JwtAuthenticationFilter
│       └── web/                   # AuthController
│
├── job/                           # Module offres & candidatures
│   ├── domain/                    # Entités : Job, Application
│   ├── application/
│   │   ├── ports/                 # JobRepository, ApplicationRepository
│   │   └── usecases/              # CreateJob, GetJobById, GetJobs, CloseJob,
│   │                              # ApplyAJob, GetApplicationsByJobId, GetCandidacies,
│   │                              # GetApplicationById, DecidateAnApplication
│   └── infrastructure/
│       ├── persistence/           # SQLJobRepository, SQLApplicationRepository, InMemory*
│       └── web/                   # JobController
│
└── core/                          # Partagé
    ├── domain/
    │   ├── exceptions/            # ConflictException, NotFoundException
    │   └── model/                 # JobStatus, ApplicationStatus, ContractType
    └── infrastructure/web/
        ├── GlobalExceptionHandler
        └── viewmodel/             # PageResponse<T>, IdResponse
```

---

## Tests

### Tests unitaires

Rapides, sans Spring, avec des repositories en mémoire (`InMemory*`).

| Fichier | Ce qui est testé |
|---------|-----------------|
| `RegisterTest` | Création de compte, doublon email |
| `LoginTest` | Connexion, email/mot de passe invalide |
| `CreateJobTest` | Création d'offre, doublon titre+entreprise |
| `GetJobByIdTest` | Récupération, 404 |
| `GetJobsTest` | Pagination, filtres combinés |
| `CloseJobTest` | Clôture, 404, déjà clôturé |
| `ApplyAJobTest` | Postulation, job inexistant, job fermé, doublon email |
| `GetCandidaciesTest` | Liste des candidatures, filtres |
| `GetApplicationByIdTest` | Récupération, 404 |
| `DecidateAnApplicationTest` | Accepter/refuser, 404, déjà traitée |

### Tests E2E (intégration)

Utilisent **Testcontainers** (PostgreSQL réel) + `MockMvc`.

| Fichier | Ce qui est testé |
|---------|-----------------|
| `RegisterE2ETest` | 201, 409 email déjà utilisé |
| `LoginE2ETest` | 200 + token, 401 email/mdp invalide |
| `CreateJobE2ETest` | 201, 409, 401 non authentifié |
| `GetJobsE2ETest` | 200 + pagination |
| `GetJobByIdE2ETest` | 200, 404 |
| `CloseJobE2ETest` | 204, 404, 409 déjà fermé |
| `ApplyAJobE2ETest` | 201, 409 doublon |
| `GetCandidaciesE2ETest` | 200 global, 200 par jobId, liste vide |
| `GetApplicationByIdE2ETest` | 200, 404 |
| `DecidateAnApplicationE2ETest` | 200, 404, 409 déjà traitée |

### Lancer les tests

```bash
# Tous les tests (Docker requis pour les E2E)
./gradlew test

# Un test spécifique
./gradlew test --tests "job_board.job_board.job.CreateJobTest"
```
