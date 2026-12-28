docker stop postgres
docker rm postgres
docker rmi postgres:1

docker build -f docker/postgres/Dockerfile -t postgres:1 .
docker run \
  --name postgres \
  --network=wishkeeper-network \
  -p 5432:5432 \
  -v ./secrets/db_password.txt:/run/secrets/db_password.txt:ro \
  -e POSTGRES_DB=WishKeeper \
  -e POSTGRES_PASSWORD_FILE=/run/secrets/db_password.txt \
  -d postgres:1