FROM postgres:16-alpine

# Scripts exécutés uniquement au premier démarrage d'un volume vide.
# L'ordre alphabétique garantit schema.sql puis data.sql.
COPY back-end/scripts/schema.sql /docker-entrypoint-initdb.d/01-schema.sql
COPY back-end/scripts/data.sql /docker-entrypoint-initdb.d/02-data.sql

# Les identifiants sont fournis à l'exécution :
# POSTGRES_DB, POSTGRES_USER, POSTGRES_PASSWORD
HEALTHCHECK --interval=5s --timeout=5s --retries=10 \
  CMD pg_isready -U "$POSTGRES_USER" -d "$POSTGRES_DB"
