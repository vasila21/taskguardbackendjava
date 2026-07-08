package com.example.taskguard.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taskguard.entity.ProjectTaskEntity;
import com.example.taskguard.exception.ResourceNotFoundException;
import com.example.taskguard.repositories.ProjectTaskRepository;

@Service
public class ProjectTaskService {
     
    @Autowired
    ProjectTaskRepository ptr;
    

    public ProjectTaskEntity saveData(ProjectTaskEntity data) {
        
        return ptr.save(data);
    }

    public List<ProjectTaskEntity> getAllData() {
        return ptr.findAll();
    }
    public ProjectTaskEntity getUserDetails(long  id){
        return ptr.findById(id).orElseThrow(()->new ResourceNotFoundException("task service not found"));
    }
    public ProjectTaskEntity updateDatabase(long  id,ProjectTaskEntity data){
          ProjectTaskEntity viewData= ptr.findById(id).orElseThrow(()->new ResourceNotFoundException("task service not found"));
        
        viewData.setId(data.getId());
        viewData.setTaskcode(data.getTaskcode());
        viewData.setInitiative(data.getInitiative());
        viewData.setMilestone(data.getMilestone());
        viewData.setTitle(data.getTitle());
        viewData.setDescription(data.getDescription());
        viewData.setPriority(data.getPriority());
        viewData.setEstimatedhours(data.getEstimatedhours());
        viewData.setLoggedhours(data.getLoggedhours());
        viewData.setDuedate(data.getDuedate());
        viewData.setAssignee(data.getAssignee());
        viewData.setStatus(data.getStatus());
        viewData.setCreatedat(data.getCreatedat());
        viewData.setUpdatedat(data.getUpdatedat());
        return ptr.save(viewData);
    
    }
    public ProjectTaskEntity getDelete(long  id){
ProjectTaskEntity v=ptr.findById(id).orElseThrow(()->new ResourceNotFoundException("task service not found"));
ptr.delete(v);
return v;
    }
    public ProjectTaskEntity patchTask(long id, ProjectTaskEntity data) {

    ProjectTaskEntity existing = ptr.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException( "task service not found"));

    if (data.getTaskcode() != null)
        existing.setTaskcode(data.getTaskcode());

    if (data.getTitle() != null)
        existing.setTitle(data.getTitle());

    if (data.getDescription() != null)
        existing.setDescription(data.getDescription());

    if (data.getPriority() != null)
        existing.setPriority(data.getPriority());

    if (data.getStatus() != null)
        existing.setStatus(data.getStatus());

    if (data.getEstimatedhours() != null)
        existing.setEstimatedhours(data.getEstimatedhours());

    if (data.getLoggedhours() != null)
        existing.setLoggedhours(data.getLoggedhours());

    if (data.getDuedate() != null)
        existing.setDuedate(data.getDuedate());

    if (data.getInitiative() != null)
        existing.setInitiative(data.getInitiative());

    if (data.getMilestone() != null)
        existing.setMilestone(data.getMilestone());

    if (data.getAssignee() != null)
        existing.setAssignee(data.getAssignee());

    if (data.getUpdatedat() != null)
        existing.setUpdatedat(data.getUpdatedat());

    return ptr.save(existing);
}

    }