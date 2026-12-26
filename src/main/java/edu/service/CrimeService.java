package edu.service;

import edu.model.Crime;
import edu.model.CrimeType;
import edu.repository.CrimeRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class CrimeService {
    private final CrimeRepository repository;

    public CrimeService() {
        this.repository = new CrimeRepository();
    }

    public Crime addCrime(Crime crime) {
        repository.save(crime);
        return crime;
    }

    public List<Crime> getAllCrimes() {
        return repository.findAll();
    }

    public Optional<Crime> getCrimeByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public Optional<Crime> getCrimeByAppId(String crimeId) {
        return repository.findByCrimeId(crimeId);
    }

    public List<Crime> getCrimesByType(CrimeType type) {
        return repository.findByField("type", type);
    }

    public void updateCrime(ObjectId id, Crime updated) {
        Bson updates = new Document("$set", new Document("crimeId", updated.getCrimeId())
                .append("title", updated.getTitle())
                .append("type", updated.getType())
                .append("location", updated.getLocation())
                .append("date", updated.getDate())
                .append("status", updated.getStatus())
                .append("xCoordinate", updated.getxCoordinate())
                .append("yCoordinate", updated.getyCoordinate()));
        repository.update(id, updates);
    }

    public void deleteCrime(ObjectId id) {
        repository.deleteById(id);
    }

    public boolean deleteCrimeByAppId(String crimeId) {
        Optional<Crime> crime = repository.findByCrimeId(crimeId);
        if (crime.isPresent()) {
            repository.deleteById(crime.get().getId());
            return true;
        }
        return false;
    }
}