package com.agrinexus.applicationcore.port;

import com.agrinexus.domain.model.Symptom;

import java.util.Collection;
import java.util.List;

public interface SymptomRepository {
    List<Symptom> findAll();

    List<Symptom> findByCodes(Collection<String> codes);
}
