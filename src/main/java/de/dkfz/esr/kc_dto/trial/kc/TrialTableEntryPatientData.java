package de.dkfz.esr.kc_dto.trial.kc;

/*-
 * #%L
 * Knowledge Connector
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
import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.AnnotationTherapy;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.EligibilityCriterion;

import java.time.OffsetDateTime;
import java.util.*;

public class TrialTableEntryPatientData extends GsonClass {

    private String pid;
    private Set<String> samples;
    private Set<TrialQueryTypeEnum> types;
    private String knowledgeBase;
    private String matchingTrialArm;
    private Collection<EligibilityCriterion> includes;
    private Collection<EligibilityCriterion> excludes;
    private Collection<AnnotationTherapy> therapies;
    private Boolean selected;
    @JsonSerialize(using = OffsetDateTimeSerializer.class)
    @JsonDeserialize(using = OffsetDateTimeDeserializer.class)
    private OffsetDateTime timestamp;

    public TrialTableEntryPatientData() {
        // empty constructor required for jackson deserialization to work properly
    }

    TrialTableEntryPatientData(TrialTableEntryPatientDataBuilder builder) {
        setPid(builder.pid);
        setSamples(builder.samples);
        setTypes(builder.types);
        setKnowledgeBase(builder.knowledgeBase);
        setMatchingTrialArm(builder.matchingTrialArm);
        setIncludes(builder.includes);
        setExcludes(builder.excludes);
        setSelected(builder.selected);
        setTherapies(builder.therapies);
        setTimestamp(builder.timestamp);
    }

    public static TrialTableEntryPatientDataBuilder builder() {
        return new TrialTableEntryPatientDataBuilder();
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public Collection<String> getSamples() {
        return samples;
    }

    public void setSamples(Set<String> samples) {
        this.samples = samples;
    }

    public Collection<TrialQueryTypeEnum> getTypes() {
        return types;
    }

    public void setTypes(Set<TrialQueryTypeEnum> types) {
        this.types = types;
    }

    public String getKnowledgeBase() {
        return knowledgeBase;
    }

    public void setKnowledgeBase(String knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
    }

    public String getMatchingTrialArm() {
        return matchingTrialArm;
    }

    public void setMatchingTrialArm(String matchingTrialArm) {
        this.matchingTrialArm = matchingTrialArm;
    }

    public Collection<EligibilityCriterion> getIncludes() {
        return includes;
    }

    public void setIncludes(Collection<EligibilityCriterion> includes) {
        this.includes = includes;
    }

    public Collection<EligibilityCriterion> getExcludes() {
        return excludes;
    }

    public void setExcludes(Collection<EligibilityCriterion> excludes) {
        this.excludes = excludes;
    }

    public Collection<AnnotationTherapy> getTherapies() {
        return therapies;
    }

    public void setTherapies(Collection<AnnotationTherapy> therapies) {
        this.therapies = therapies;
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
        return Objects.hash(this.pid, Optional.ofNullable(this.samples).orElseGet(HashSet::new),
                Optional.ofNullable(this.types).orElseGet(HashSet::new), this.knowledgeBase, this.matchingTrialArm,
                Optional.ofNullable(this.includes).orElseGet(ArrayList::new),
                Optional.ofNullable(this.excludes).orElseGet(ArrayList::new),
                Optional.ofNullable(this.therapies).orElseGet(ArrayList::new), this.selected);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialTableEntryPatientData)) {
            return false;
        }
        TrialTableEntryPatientData patientData = (TrialTableEntryPatientData) obj;
        return patientData.hashCode() == this.hashCode();
    }
}
