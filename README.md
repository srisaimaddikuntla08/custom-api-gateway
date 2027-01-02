# Custom API Gateway local databases

The root `docker-compose.yml` runs one MySQL server with three service databases:

- `api-management-service`
- `api-gateway-service`
- `api-history-service`

Each microservice uses the development MySQL account `user` / `password`, with privileges on these databases only. The services run on the host from IntelliJ, so their JDBC URLs use `localhost:3306`. Workbench runs in Docker and uses the MySQL service hostname `mysql:3306`.

Start the database and browser-based Workbench from the repository root:

```powershell
docker compose up -d
```

Open **https://localhost:3001**. The Workbench web UI credentials are `workbench` / `local_workbench_password`. Accept the browser's local self-signed certificate warning. A default connection named **Custom API Gateway MySQL** is preconfigured; enter the MySQL password `password` if Workbench prompts. The connection defaults to `api-management-service`; the other two databases are visible in the schema browser.

The MySQL initialization script runs only when MySQL initializes an empty data volume. For an existing volume, apply it once with:

```powershell
Get-Content .\mysql\init\01-create-service-databases.sql -Raw | docker compose exec -T mysql mysql -uroot -ppassword
```

The passwords above are for local development only. Replace them before using this setup outside a trusted local machine.
