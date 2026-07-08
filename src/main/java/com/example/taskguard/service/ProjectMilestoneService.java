
package com.example.taskguard.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taskguard.entity.ProjectMilestoneEntity;
import com.example.taskguard.exception.ResourceNotFoundException;
import com.example.taskguard.repositories.ProjectMilestoneRepository;

@Service
public class ProjectMilestoneService {  
    @Autowired
    ProjectMilestoneRepository pmr;
      public ProjectMilestoneEntity saveData(ProjectMilestoneEntity data) {
        
        return pmr.save(data);
    }

    public List<ProjectMilestoneEntity> getAllData() {
        return pmr.findAll();
    }
    public ProjectMilestoneEntity getUserDetails(long  id){
        return pmr.findById(id).orElseThrow(()->new ResourceNotFoundException(" milestone not found"));
    }
    public ProjectMilestoneEntity updateDatabase(long  id,ProjectMilestoneEntity data){
        ProjectMilestoneEntity viewData= pmr.findById(id).orElseThrow(()->new ResourceNotFoundException("milestone not found"));
        
        viewData.setId(data.getId());
        viewData.setInitiative(data.getInitiative());
        viewData.setTitle(data.getTitle());
        viewData.setTargetdate(data.getTargetdate());
        viewData.setAllocatedhours(data.getAllocatedhours());
        viewData.setStatus(data.getStatus());
        viewData.setCreatedat(data.getCreatedat());
    
        return pmr.save(viewData);
    
    }
    public ProjectMilestoneEntity getDelete(long  id){
ProjectMilestoneEntity v=pmr.findById(id).orElseThrow(()->new ResourceNotFoundException("milestone not found"));
pmr.delete(v);
return v;
    }
    public ProjectMilestoneEntity patchMilestone(long id, ProjectMilestoneEntity data) {

    ProjectMilestoneEntity existing = pmr.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException( "milestone not found"));

    if (data.getInitiative() != null)
        existing.setInitiative(data.getInitiative());

    if (data.getTitle() != null)
        existing.setTitle(data.getTitle());

    if (data.getTargetdate() != null)
        existing.setTargetdate(data.getTargetdate());

    if (data.getAllocatedhours() != null)
        existing.setAllocatedhours(data.getAllocatedhours());

    if (data.getStatus() != null)
        existing.setStatus(data.getStatus());

    if (data.getCreatedat() != null)
        existing.setCreatedat(data.getCreatedat());

    return pmr.save(existing);
}

    
    }



