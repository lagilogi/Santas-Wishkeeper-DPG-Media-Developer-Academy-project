make && docker buildx build \
  --platform linux/amd64 -f docker/app/Dockerfile \
  -t 828874705985.dkr.ecr.eu-west-1.amazonaws.com/ecr-repository:wishkeeper-v1 \
  --push .