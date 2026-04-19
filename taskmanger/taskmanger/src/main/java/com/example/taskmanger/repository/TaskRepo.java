package com.example.taskmanger.repository;

import com.example.taskmanger.entity.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepo extends JpaRepository<Tasks,Integer> {

}
