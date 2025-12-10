package de.dkfz.esr.kc_dto.trial.kdb;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 - 2023 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 * 
 * For more Details see LICENSE.txt
 * #L%
 */

import com.google.gson.annotations.SerializedName;
import de.dkfz.esr.json_library.GsonClass;

import java.util.Objects;

public class BiomarkerSequenceOntology extends GsonClass {

    @SerializedName(value = "sequence-ontology/id")
    private String id;
    @SerializedName(value = "sequence-ontology/soId")
    private String sequenceOntologyId;
    @SerializedName(value = "sequence-ontology/name")
    private String name;
    @SerializedName(value = "sequence-ontology/def")
    private String definition;

    public BiomarkerSequenceOntology() {
        // empty constructor required for jackson deserialization to work properly
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSequenceOntologyId() {
        return sequenceOntologyId;
    }

    public void setSequenceOntologyId(String sequenceOntologyId) {
        this.sequenceOntologyId = sequenceOntologyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.sequenceOntologyId, this.name, this.definition);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BiomarkerSequenceOntology)) {
            return false;
        }
        BiomarkerSequenceOntology bmso = (BiomarkerSequenceOntology) obj;
        return bmso.hashCode() == this.hashCode();
    }
}
