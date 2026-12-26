package edu.service;

import edu.model.Prisoner;
import edu.repository.PrisonerRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class PrisonerService {
    private final PrisonerRepository repository;

    public PrisonerService() {
        this.repository = new PrisonerRepository();
    }

    public void addPrisoner(Prisoner prisoner) {
        repository.save(prisoner);
    }

    public List<Prisoner> getAllPrisoners() {
        return repository.findAll();
    }

    public Optional<Prisoner> getPrisonerByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public Optional<Prisoner> getPrisonerByAppId(String prisonerId) {
        return repository.findByPrisonerId(prisonerId);
    }

    public List<Prisoner> getPrisonersByCriminalRecordId(ObjectId criminalRecordId) {
        return repository.findByField("criminalRecordId", criminalRecordId);
    }

    public List<Prisoner> getPrisonersByChargeSheetId(ObjectId chargeSheetId) {
        return repository.findByField("chargeSheetId", chargeSheetId);
    }

    public void updatePrisoner(ObjectId id, Prisoner updated) {
        Bson updates = new Document("$set", new Document("prisonerId", updated.getPrisonerId())
                .append("name", updated.getName())
                .append("criminalRecordId", updated.getCriminalRecordId())
                .append("chargeSheetId", updated.getChargeSheetId())
                .append("crime", updated.getCrime())
                .append("prison", updated.getPrison())
                .append("sentence", updated.getSentence())
                .append("status", updated.getStatus())
                .append("dateIncarcerated", updated.getDateIncarcerated())
                .append("addedBy", updated.getAddedBy()));
        repository.update(id, updates);
    }

    public void deletePrisoner(ObjectId id) {
        repository.deleteById(id);
    }

    public boolean deletePrisonerByAppId(String prisonerId) {
        Optional<Prisoner> prisoner = repository.findByPrisonerId(prisonerId);
        if (prisoner.isPresent()) {
            repository.deleteById(prisoner.get().getId());
            return true;
        }
        return false;
    }
}