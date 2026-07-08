package com.example.taskguard.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taskguard.entity.TaskSubmissionEntity;
import com.example.taskguard.exception.ResourceNotFoundException;
import com.example.taskguard.repositories.TaskSubmissionRepository;

@Service
public class TaskSubmissionService {
    
    @Autowired
    TaskSubmissionRepository tsr;
     

    public TaskSubmissionEntity saveData(TaskSubmissionEntity data) {
        return tsr.save(data);
    }

    public List<TaskSubmissionEntity> getAllData() {
        return tsr.findAll();
    }
    public TaskSubmissionEntity getUserDetails(long  id){
        return tsr.findById(id).orElseThrow(()->new ResourceNotFoundException("task submission not found"));
    }
    public TaskSubmissionEntity updateDatabase(long  id,TaskSubmissionEntity data){
        TaskSubmissionEntity viewData=tsr.findById(id).orElseThrow(()->new ResourceNotFoundException("task submission not found"));
        
        viewData.setId(data.getId());
        viewData.setTask(data.getTask());
        viewData.setContributor(data.getContributor());
        viewData.setHoursspent(data.getHoursspent());
        viewData.setSubmissionnotes(data.getSubmissionnotes());
        viewData.setReviewerfeedback(data.getReviewerfeedback());
         viewData.setCompletionstatus(data.getCompletionstatus());
          viewData.setSubmittedat(data.getSubmittedat());
        return tsr.save(viewData);
    
    }
    public TaskSubmissionEntity getDelete(long  id){
TaskSubmissionEntity d=tsr.findById(id).orElseThrow(()->new ResourceNotFoundException("system account not found"));
tsr.delete(d);
return d;
    }
    public TaskSubmissionEntity patchSubmission(long id, TaskSubmissionEntity data) {

    TaskSubmissionEntity existing = tsr.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException( "task submission not found"));

    if (data.getTask() != null)
        existing.setTask(data.getTask());

    if (data.getContributor() != null)
        existing.setContributor(data.getContributor());

    if (data.getHoursspent() != null)
        existing.setHoursspent(data.getHoursspent());

    if (data.getSubmissionnotes() != null)
        existing.setSubmissionnotes(data.getSubmissionnotes());

    if (data.getReviewerfeedback() != null)
        existing.setReviewerfeedback(data.getReviewerfeedback());

    if (data.getCompletionstatus() != null)
        existing.setCompletionstatus(data.getCompletionstatus());

    if (data.getSubmittedat() != null)
        existing.setSubmittedat(data.getSubmittedat());

    return tsr.save(existing);
}

    }

