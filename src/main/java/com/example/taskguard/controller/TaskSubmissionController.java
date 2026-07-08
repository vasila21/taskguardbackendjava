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

import com.example.taskguard.entity.TaskSubmissionEntity;
import com.example.taskguard.service.TaskSubmissionService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/submission")
public class TaskSubmissionController {
  @Autowired
  TaskSubmissionService tss;
  @PostMapping("/postData")
  public TaskSubmissionEntity saveData(@Valid@RequestBody TaskSubmissionEntity data) {
      return tss.saveData(data);
  }
  @GetMapping("/get")
  public List <TaskSubmissionEntity> getData(){
    return tss.getAllData();
  }
     @GetMapping("/get/{id}")
    public TaskSubmissionEntity getUserData(@PathVariable int id)
    {
        return tss.getUserDetails(id);
    }
     @PutMapping("/get/{id}")
     public TaskSubmissionEntity updateData(@PathVariable long  id,@Valid @RequestBody TaskSubmissionEntity data){
        return tss.updateDatabase(id,data);
     }
     @DeleteMapping("/get/{id}")
  public ResponseEntity<?> getDeleteData(@PathVariable long  id){
    try {
      TaskSubmissionEntity getData = tss.getDelete(id);
      return ResponseEntity.status(HttpStatus.OK).body(getData);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }
  }
  @PatchMapping("/patch/{id}")
public TaskSubmissionEntity patchData(
        @PathVariable long id,
        @RequestBody TaskSubmissionEntity data) {
    return tss.patchSubmission(id, data);
}

}

