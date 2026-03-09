
# BAS - Breach & Attack Simulation Platform



## Quick Deploy

### Prerequisites

- Docker Engine + Compose v2

- 16GB RAM, 30GB disk space

- Linux or WSL2 (Ubuntu 24.04)

### 1. Clone

```bash

git clone -b bas-main https://github.com/sam143code-cell/bas.git

cd bas

```

### 2. Setup directories (run once)

```bash

sudo mkdir -p /var/lib/bas/{postgres,minio,elasticsearch}

sudo chown -R 999:999 /var/lib/bas/postgres

sudo chown -R 1000:1000 /var/lib/bas/minio

sudo chown -R 1000:1000 /var/lib/bas/elasticsearch

sudo sysctl -w vm.max_map_count=262144

echo "vm.max_map_count=262144" | sudo tee -a /etc/sysctl.conf

```

### 3. Configure credentials

```bash

cp .env.example .env

# Edit .env with your passwords

```

### 4. Build & Run

```bash

docker compose build   # ~8-10 minutes

docker compose up -d

```

### 5. Access

- URL: http://localhost:8080

- Email: `admin@bas.io`

- Password: set in `.env`

---

## Frontend Development

```bash

cd bas-front

yarn install

yarn start   # hot reload on http://localhost:3000

```

### Key frontend files

| File | Purpose |

|------|---------|

| `src/components/ThemeDark.ts` | Colors & theme |

| `src/static/images/` | Logos & icons |

| `src/public/components/login/Login.tsx` | Login page |

| `src/admin/components/nav/LeftBar.tsx` | Sidebar nav |

| `src/utils/lang/en.json` | UI text strings |

---

## Stack

- **Backend**: Java 21 + Spring Boot

- **Frontend**: React + TypeScript + MUI

- **Database**: PostgreSQL 17

- **Storage**: MinIO (S3-compatible)

- **Queue**: RabbitMQ

- **Search**: Elasticsearch 8

## Credentials file (`.env`)

```

POSTGRES_USER=bas

POSTGRES_PASSWORD=<your-password>

MINIO_USER=minioadmin

MINIO_PASSWORD=<your-password>

BAS_ADMIN_EMAIL=admin@bas.io

BAS_ADMIN_PASSWORD=<your-password>

BAS_ADMIN_TOKEN=<uuid>

```

> ⚠️ Never commit `.env` to version control.

