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

import com.example.taskguard.entity.ProjectTaskEntity;
import com.example.taskguard.service.ProjectTaskService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/task")
public class ProjectTaskController {
  @Autowired
   ProjectTaskService pts;
  @PostMapping("/postData")
  public  ProjectTaskEntity saveData(@Valid @RequestBody  ProjectTaskEntity data) {
      return pts.saveData(data);
  }
  @GetMapping("/get")
  public List < ProjectTaskEntity> getData(){
    return pts.getAllData();
  }
     @GetMapping("/get/{id}")
    public ProjectTaskEntity getUserData(@PathVariable int id)
    {
        return pts.getUserDetails(id);
    }
     @PutMapping("/get/{id}")
     public  ProjectTaskEntity updateData(@PathVariable long  id,@Valid @RequestBody  ProjectTaskEntity data){
        return pts.updateDatabase(id,data);
     }
     @DeleteMapping("/{id}")
  public ResponseEntity<?> getDeleteData(@PathVariable long  id){
    try {
       ProjectTaskEntity getData = pts.getDelete(id);
      return ResponseEntity.status(HttpStatus.OK).body(getData);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }
  }
  @PatchMapping("/patch/{id}")
public ProjectTaskEntity patchTask(
        @PathVariable long id,
        @RequestBody ProjectTaskEntity data) {
    return pts.patchTask(id, data);
}
 
}



