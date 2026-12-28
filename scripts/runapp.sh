docker stop java-app
docker rm java-app
docker rmi java-app:1

docker build -f docker/app/Dockerfile -t java-app:1 .
docker run \
  --name java-app \
  --network=wishkeeper-network \
  -p 8080:8080 \
  -v ./secrets/db_password.txt:/run/secrets/db_password.txt:ro \
  -e POSTGRES_PASSWORD_FILE=/run/secrets/db_password.txt \
  -d java-app:1