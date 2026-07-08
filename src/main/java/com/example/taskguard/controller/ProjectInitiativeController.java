package com.example.taskguard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskguard.entity.ProjectInitiativeEntity;
import com.example.taskguard.service.ProjectInitiativeService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/initiative")
public class ProjectInitiativeController {
  @Autowired
  ProjectInitiativeService pis;
  @PostMapping("/postData")
  public ProjectInitiativeEntity saveData(@Valid @RequestBody ProjectInitiativeEntity data) {
      return pis.saveData(data);
  }
  @GetMapping("/get")
  public List <ProjectInitiativeEntity> getData(){
    return pis.getAllData();
  }
     @GetMapping("/get/{id}")
     
    public ProjectInitiativeEntity getUserData(@PathVariable long id)
    {
        return pis.getUserDetails(id);
    }
     @PutMapping("/get/{id}")
     public ProjectInitiativeEntity updateData(@PathVariable long  id,@Valid @RequestBody ProjectInitiativeEntity data){
        return pis.updateDatabase(id,data);
     }
     @DeleteMapping("/get/{id}")
  public ResponseEntity<?> getDeleteData(@PathVariable long  id){
    try {
      ProjectInitiativeEntity getData = pis.getDelete(id);
      return ResponseEntity.status(HttpStatus.OK).body(getData);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }
  }
  @PatchMapping("/patch/{id}")
public ProjectInitiativeEntity patchInitiative(
        @PathVariable long id,
        @RequestBody ProjectInitiativeEntity data) {
    return pis.patchInitiative(id, data);
}
 
}


