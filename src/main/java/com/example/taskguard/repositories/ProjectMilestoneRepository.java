
package com.example.taskguard.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.taskguard.entity.ProjectMilestoneEntity;
@Repository 
public interface ProjectMilestoneRepository extends JpaRepository<ProjectMilestoneEntity,Long>{

}

