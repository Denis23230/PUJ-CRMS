package edu.service;

import edu.model.ChargeSheet;
import edu.repository.ChargeSheetRepository;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ChargeSheetService {
    private final ChargeSheetRepository repository;

    public ChargeSheetService() {
        this.repository = new ChargeSheetRepository();
    }

    public void addChargeSheet(ChargeSheet chargeSheet) {
        repository.save(chargeSheet);
    }

    public List<ChargeSheet> getAllChargeSheets() {
        return repository.findAll();
    }

    public Optional<ChargeSheet> getChargeSheetByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public Optional<ChargeSheet> getChargeSheetByCaseNumber(String caseNumber) {
        return repository.findByCaseNumber(caseNumber);
    }

    public List<ChargeSheet> getChargeSheetsByCriminalRecordId(ObjectId criminalRecordId) {
        return repository.findByField("criminalRecordId", criminalRecordId);
    }

    public void updateChargeSheet(ObjectId id, ChargeSheet updated) {
        Bson updates = new Document("$set", new Document("caseNumber", updated.getCaseNumber())
                .append("criminalRecordId", updated.getCriminalRecordId())
                .append("criminalName", updated.getCriminalName())
                .append("crimeTitle", updated.getCrimeTitle())
                .append("charges", updated.getCharges())
                .append("dateFiled", updated.getDateFiled())
                .append("status", updated.getStatus())
                .append("filedBy", updated.getFiledBy()));
        repository.update(id, updates);
    }

    public void deleteChargeSheet(ObjectId id) {
        repository.deleteById(id);
    }

    public boolean deleteChargeSheetByCaseNumber(String caseNumber) {
        Optional<ChargeSheet> chargeSheet = repository.findByCaseNumber(caseNumber);
        if (chargeSheet.isPresent()) {
            repository.deleteById(chargeSheet.get().getId());
            return true;
        }
        return false;
    }
}