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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskguard.entity.SystemAccountEntity;
import com.example.taskguard.service.SystemAccountService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/account")
public class SystemAccountController {
  @Autowired
  SystemAccountService sas;
  @PostMapping("/postData")
  
  public SystemAccountEntity saveData(@Valid @RequestBody SystemAccountEntity data) {
      return sas.saveData(data);
  }

  @GetMapping("/get")
  public List <SystemAccountEntity> getData(){
    return sas.getAllData();
  }
     @GetMapping("/get/{id}")
    public SystemAccountEntity getUserData(@PathVariable int id)
    {
        return sas.getUserDetails(id);
    }
     @PutMapping("/get/{id}")
     public SystemAccountEntity updateData(@PathVariable long  id,@Valid @RequestBody SystemAccountEntity data){
        return sas.updateDatabase(id,data);
     }
     @DeleteMapping("/get/{id}")
  public ResponseEntity<?> getDeleteData(@PathVariable long  id){
    try {
      SystemAccountEntity getData = sas.getDelete(id);
      return ResponseEntity.status(HttpStatus.OK).body(getData);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }
  }
  
  @PatchMapping("/patch/{id}")
public SystemAccountEntity patchAccount(
        @PathVariable long id,
         @RequestBody SystemAccountEntity data) {
    return sas.patchAccount(id, data);
}
 @PostMapping("/generateToken")
public String generateToken(
        @RequestParam("gmail") String gmail) {

    return sas.generateToken(gmail);
}
}

