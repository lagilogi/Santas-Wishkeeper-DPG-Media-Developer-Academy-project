docker network create -d bridge wishkeeper-network

bash ./scripts/runpostgres.sh
bash ./scripts/runapp.sh