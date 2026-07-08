
package com.example.taskguard.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.taskguard.entity.TaskSubmissionEntity;
@Repository
public interface TaskSubmissionRepository extends JpaRepository<TaskSubmissionEntity,Long>{

}
