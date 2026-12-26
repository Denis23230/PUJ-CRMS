package edu.service;

import edu.model.CriminalRecord;
import edu.repository.CriminalRecordRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class CriminalRecordService {
    private final CriminalRecordRepository repository;

    public CriminalRecordService() {
        this.repository = new CriminalRecordRepository();
    }

    public CriminalRecord addRecord(CriminalRecord record) {
        repository.save(record);
        return record;
    }

    public List<CriminalRecord> getAllRecords() {
        return repository.findAll();
    }

    public Optional<CriminalRecord> findRecordByAppId(String recordId) {
        return repository.findByRecordId(recordId);
    }

    public Optional<CriminalRecord> findRecordByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public void updateRecord(ObjectId id, CriminalRecord updated) {
        Bson updates = new Document("$set", new Document("recordId", updated.getRecordId())
                .append("name", updated.getName())
                .append("crime", updated.getCrime())
                .append("sentenceYears", updated.getSentenceYears())
                .append("gender", updated.getGender())
                .append("nationality", updated.getNationality())
                .append("bailStatus", updated.getBailStatus())
                .append("jailTerm", updated.getJailTerm()));
        repository.update(id, updates);
    }

    public void deleteRecord(ObjectId id) {
        repository.deleteById(id);
    }

    public boolean deleteRecordByAppId(String recordId) {
        Optional<CriminalRecord> record = repository.findByRecordId(recordId);
        if (record.isPresent()) {
            repository.deleteById(record.get().getId());
            return true;
        }
        return false;
    }
}