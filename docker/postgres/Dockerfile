FROM postgres:16

# Copy initialization scripts
COPY init/ /docker-entrypoint-initdb.d/

# PostgreSQL will automatically run any *.sql files in /docker-entrypoint-initdb.d
# on first startup
