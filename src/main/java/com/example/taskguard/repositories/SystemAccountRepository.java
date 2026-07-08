
package com.example.taskguard.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.taskguard.entity.SystemAccountEntity;

@Repository
public interface SystemAccountRepository extends JpaRepository<SystemAccountEntity,Long>{

    Optional<SystemAccountEntity> findByGmail(String gmail);


}