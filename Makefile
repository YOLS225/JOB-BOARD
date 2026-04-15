
up:
	docker compose -f compose.yaml -p job-board up -d

down:
	docker compose -f compose.yaml -p job-board down \
	&& docker compose rm -fsv \
	&& docker volume rm job-board_postgres_data

reset: down up

test:
	./gradlew test



