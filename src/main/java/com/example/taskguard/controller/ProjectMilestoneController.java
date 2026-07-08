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

import com.example.taskguard.entity.ProjectMilestoneEntity;
import com.example.taskguard.service.ProjectMilestoneService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/milestone")
public class ProjectMilestoneController {
  @Autowired
  ProjectMilestoneService pms;
  @PostMapping("/postData")
  public ProjectMilestoneEntity saveData(@Valid @RequestBody ProjectMilestoneEntity data) {
      return pms.saveData(data);
  }
  @GetMapping("/get")
  public List <ProjectMilestoneEntity> getData(){
    return pms.getAllData();
  }
     @GetMapping("/get/{id}")
    public ProjectMilestoneEntity getUserData(@PathVariable int id)
    {
        return pms.getUserDetails(id);
    }
     @PutMapping("/get/{id}")
     public ProjectMilestoneEntity updateData(@PathVariable long  id,@Valid @RequestBody ProjectMilestoneEntity data){
        return pms.updateDatabase(id,data);
     }
     @DeleteMapping("/{id}")
  public ResponseEntity<?> getDeleteData(@PathVariable long  id){
    try {
      ProjectMilestoneEntity getData = pms.getDelete(id);
      return ResponseEntity.status(HttpStatus.OK).body(getData);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }
  }
  @PatchMapping("/patch/{id}")
public ProjectMilestoneEntity patchMilestone(
        @PathVariable long id,
        @RequestBody ProjectMilestoneEntity data) {
    return pms.patchMilestone(id, data);
}
 
}


