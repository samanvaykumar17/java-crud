

docker compose up --build -d (for new changes)
docker compose up -d (eisting)

docker ps 

docker logs -f crud-backend

http://localhost:8080/api/hello

docker compose down


Testing:

curl -X POST http://localhost:8080/api/tasks \
-H "Content-Type: application/json" \
-d '{
  "title": "Learn Spring Boot",
  "description": "Build my first REST API",
  "completed": false
}'



curl http://localhost:8080/api/tasks

curl -X PUT http://localhost:8080/api/tasks/1 \
-H "Content-Type: application/json" \
-d '{
  "title": "Learn Spring Boot and Docker",
  "description": "Complete my TODO application",
  "completed": true
}'


curl -X DELETE http://localhost:8080/api/tasks/1



