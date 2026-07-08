

package com.example.taskguard.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.taskguard.entity.ProjectTaskEntity;
@Repository 
public interface ProjectTaskRepository extends JpaRepository<ProjectTaskEntity,Long>{

}
