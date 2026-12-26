package com.agrinexus.infrastructure.adapter;

import com.agrinexus.applicationcore.port.SymptomRepository;
import com.agrinexus.domain.model.Symptom;
import com.agrinexus.infrastructure.entity.SymptomEntity;
import com.agrinexus.infrastructure.repository.SpringDataSymptomRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public class JpaSymptomRepositoryAdapter implements SymptomRepository {

    private final SpringDataSymptomRepository repository;

    public JpaSymptomRepositoryAdapter(SpringDataSymptomRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Symptom> findAll() {
        return repository.findAllByOrderByPartAffectedAscNameAsc().stream().map(this::toDomain).toList();
    }

    @Override
    public List<Symptom> findByCodes(Collection<String> codes) {
        if (codes == null || codes.isEmpty()) {
            return List.of();
        }
        return repository.findByCodeIn(codes).stream().map(this::toDomain).toList();
    }

    private Symptom toDomain(SymptomEntity e) {
        return new Symptom(e.getId(), e.getCode(), e.getName(), e.getPartAffected(), e.getDescription());
    }
}
