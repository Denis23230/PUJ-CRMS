package edu.service;

import edu.model.Complaint;
import edu.repository.ComplaintRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ComplaintService {
    private final ComplaintRepository repository;

    public ComplaintService() {
        this.repository = new ComplaintRepository();
    }

    public void addComplaint(Complaint complaint) {
        repository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return repository.findAll();
    }

    public Optional<Complaint> getComplaintById(ObjectId id) {
        return repository.findById(id);
    }

    public List<Complaint> getComplaintsByReporter(String reportedBy) {
        return repository.findByField("reportedBy", reportedBy);
    }

    public void updateComplaint(ObjectId id, Complaint updated) {
        Bson updates = new Document("$set", new Document("title", updated.getTitle())
                .append("category", updated.getCategory())
                .append("location", updated.getLocation())
                .append("date", updated.getDate())
                .append("status", updated.getStatus())
                .append("description", updated.getDescription())
                .append("reportedBy", updated.getReportedBy()));
        repository.update(id, updates);
    }

    public void deleteComplaint(ObjectId id) {
        repository.deleteById(id);
    }
}