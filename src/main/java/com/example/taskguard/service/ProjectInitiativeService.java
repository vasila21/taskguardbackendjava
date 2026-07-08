package com.example.taskguard.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taskguard.entity.ProjectInitiativeEntity;
import com.example.taskguard.exception.ResourceNotFoundException;
import com.example.taskguard.repositories.ProjectInitiativeRepository;

@Service
public class ProjectInitiativeService {   
    @Autowired
    ProjectInitiativeRepository pir;

    public ProjectInitiativeEntity saveData(ProjectInitiativeEntity data) {
        return pir.save(data);
    }

    public List<ProjectInitiativeEntity> getAllData() {
        return pir.findAll();
    }
    public ProjectInitiativeEntity getUserDetails(long  id){
        return pir.findById(id).orElseThrow(()->new ResourceNotFoundException ("initiative not found"));
    }
    public ProjectInitiativeEntity updateDatabase(long  id,ProjectInitiativeEntity data){
        ProjectInitiativeEntity viewData= pir.findById(id).orElseThrow(()->new ResourceNotFoundException("initiative not found"));
        
       
        viewData.setProjectcode(data.getProjectcode());
        viewData.setTitle(data.getTitle());
        viewData.setDescription(data.getDescription());
        viewData.setBudgetallocated(data.getBudgetallocated());
        viewData.setBudgetconsumed(data.getBudgetconsumed());
        viewData.setStartdate(data.getStartdate());
        viewData.setTargetenddate(data.getTargetenddate());
        viewData.setDirector(data.getDirector());
        viewData.setStatus(data.getStatus());
        viewData.setCreatedat(data.getCreatedat());
        viewData.setUpdatedat(data.getUpdatedat());
        return pir.save(viewData);
    
    }
    public ProjectInitiativeEntity getDelete(long  id){
ProjectInitiativeEntity v=pir.findById(id).orElseThrow(()->new ResourceNotFoundException("initiative not found"));
pir.delete(v);
return v;
    }
    public ProjectInitiativeEntity patchInitiative(long id, ProjectInitiativeEntity data) {

    ProjectInitiativeEntity existing = pir.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException( " initiative user not found"));

    if (data.getProjectcode() != null)
        existing.setProjectcode(data.getProjectcode());

    if (data.getTitle() != null)
        existing.setTitle(data.getTitle());

    if (data.getDescription() != null)
        existing.setDescription(data.getDescription());

    if (data.getBudgetallocated() != null)
        existing.setBudgetallocated(data.getBudgetallocated());

    if (data.getBudgetconsumed() != null)
        existing.setBudgetconsumed(data.getBudgetconsumed());

    if (data.getStartdate() != null)
        existing.setStartdate(data.getStartdate());

    if (data.getTargetenddate() != null)
        existing.setTargetenddate(data.getTargetenddate());

    if (data.getDirector() != null)
        existing.setDirector(data.getDirector());

    if (data.getStatus() != null)
        existing.setStatus(data.getStatus());

    if (data.getUpdatedat() != null)
        existing.setUpdatedat(data.getUpdatedat());

    return pir.save(existing);
}

    
    }

