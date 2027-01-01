

docker compose up --build -d (for new changes)
docker compose up -d (eisting)

docker ps 

docker logs -f crud-backend

http://localhost:8080/api/hello

docker compose down


Testing:

curl http://localhost:8080/api/tasks



curl -X POST http://localhost:8080/api/tasks \
-H "Content-Type: application/json" \
-d '{
  "title": "Learn Spring Boot",
  "description": "Build my first REST API",
  "completed": false
}'




curl -X PUT http://localhost:8080/api/tasks/1 \
-H "Content-Type: application/json" \
-d '{
  "title": "Learn Spring Boot and Docker",
  "description": "Complete my TODO application",
  "completed": true
}'


curl -X DELETE http://localhost:8080/api/tasks/1




My suggestion: Don't stop at basic CRUD. You're ready to move towards intermediate Spring Boot development.
What I recommend learning next
Level	Topic
1	DTOs and ModelMapper
2	Exception handling using @ControllerAdvice
3	Bean validation (@Valid, @NotNull, @NotBlank)
4	Spring Security and JWT authentication
5	Pagination and sorting
6	Entity relationships (OneToMany, ManyToOne)
7	Unit testing with JUnit and Mockito
8	Docker and deployment
9	Microservices
One challenge for you
Try upgrading your Task Management application with:
1. User registration and login.
2. JWT authentication.
3. Each user can create their own tasks.
4. Add task status: TODO, IN_PROGRESS, COMPLETED.
5. Add pagination to the GET API.

