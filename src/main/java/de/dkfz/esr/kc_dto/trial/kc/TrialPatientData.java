package de.dkfz.esr.kc_dto.trial.kc;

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

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.OffsetDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.OffsetDateTimeSerializer;
import de.dkfz.esr.kc_dto.enums.trial.TrialQueryTypeEnum;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.AnnotationTrialArm;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

public class TrialPatientData extends GsonClass {

    private UUID id;
    private String pid;
    private String sample;
    private TrialQueryTypeEnum type;
    private String knowledgeBase;
    private AnnotationTrialArm matchingTrialArm;
    private Boolean selected;
    @JsonSerialize(using = OffsetDateTimeSerializer.class)
    @JsonDeserialize(using = OffsetDateTimeDeserializer.class)
    private OffsetDateTime timestamp;

    public TrialPatientData() {
        // empty constructor required for jackson deserialization to work properly
    }

    TrialPatientData(TrialPatientDataBuilder builder) {
        setId(builder.id);
        setPid(builder.pid);
        setSample(builder.sample);
        setType(builder.type);
        setKnowledgeBase(builder.knowledgeBase);
        setMatchingTrialArm(builder.matchingTrialArm);
        setSelected(builder.isSelected);
        setTimestamp(builder.timestamp);
    }

    public static TrialPatientDataBuilder builder() {
        return new TrialPatientDataBuilder();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getSample() {
        return sample;
    }

    public void setSample(String sample) {
        this.sample = sample;
    }

    public TrialQueryTypeEnum getType() {
        return type;
    }

    public void setType(TrialQueryTypeEnum type) {
        this.type = type;
    }

    public String getKnowledgeBase() {
        return knowledgeBase;
    }

    public void setKnowledgeBase(String knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
    }

    public AnnotationTrialArm getMatchingTrialArm() {
        return matchingTrialArm;
    }

    public void setMatchingTrialArm(AnnotationTrialArm matchingTrialArm) {
        this.matchingTrialArm = matchingTrialArm;
    }

    public Boolean getSelected() {
        return selected;
    }

    public void setSelected(Boolean selected) {
        this.selected = selected;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.pid, this.sample, this.type, this.knowledgeBase, this.matchingTrialArm,
                this.selected);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialPatientData)) {
            return false;
        }
        TrialPatientData trialPatientData = (TrialPatientData) obj;
        return trialPatientData.hashCode() == this.hashCode();
    }
}
