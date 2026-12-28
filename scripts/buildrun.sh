make build re
docker rmi java-app
docker build . -t java-app:1
docker run java-app:1