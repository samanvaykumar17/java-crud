package com.samanvay.crud.repository;

import com.samanvay.crud.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}


/*

You don't need to implement CRUD methods manually.

JpaRepository already provides:
Method	Purpose
save()	Insert or update
findAll()	Get all tasks
findById()	Find task by ID
deleteById()	Delete task
existsById()	Check whether task exists

*/