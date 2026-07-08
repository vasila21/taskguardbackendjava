
package com.example.taskguard.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.taskguard.entity.ProjectInitiativeEntity;
@Repository
public interface ProjectInitiativeRepository extends JpaRepository<ProjectInitiativeEntity,Long>{

}

