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

import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.trial.TrialQueryTypeEnum;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.AnnotationTherapy;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.EligibilityCriterion;

import java.time.OffsetDateTime;
import java.util.*;

public class TrialTableEntryPatientDataBuilder extends GsonClass {

    String pid;
    Set<String> samples;
    Set<TrialQueryTypeEnum> types;
    String knowledgeBase;
    String matchingTrialArm;
    Collection<EligibilityCriterion> includes;
    Collection<EligibilityCriterion> excludes;
    Collection<AnnotationTherapy> therapies;
    Boolean selected;
    OffsetDateTime timestamp;

    TrialTableEntryPatientDataBuilder() {
        this.samples = new HashSet<>();
        this.types = new HashSet<>();
        this.includes = new ArrayList<>();
        this.excludes = new ArrayList<>();
        this.therapies = new ArrayList<>();
    }

    public TrialTableEntryPatientDataBuilder pid(String pid) {
        this.pid = pid;
        return this;
    }

    public TrialTableEntryPatientDataBuilder sample(String sample) {
        if (Objects.nonNull(sample)) {
            this.samples.add(sample);
        }
        return this;
    }

    public TrialTableEntryPatientDataBuilder type(TrialQueryTypeEnum type) {
        if (Objects.nonNull(type)) {
            this.types.add(type);
        }
        return this;
    }

    public TrialTableEntryPatientDataBuilder knowledgeBase(String knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
        return this;
    }

    public TrialTableEntryPatientDataBuilder matchingTrialArm(String matchingTrialArm) {
        this.matchingTrialArm = matchingTrialArm;
        return this;
    }

    public TrialTableEntryPatientDataBuilder includes(Collection<EligibilityCriterion> includes) {
        this.includes = includes;
        return this;
    }

    public TrialTableEntryPatientDataBuilder excludes(Collection<EligibilityCriterion> excludes) {
        this.excludes = excludes;
        return this;
    }

    public TrialTableEntryPatientDataBuilder therapies(Collection<AnnotationTherapy> therapies) {
        this.therapies = therapies;
        return this;
    }

    public TrialTableEntryPatientDataBuilder selected(Boolean selected) {
        this.selected = selected;
        return this;
    }

    public TrialTableEntryPatientDataBuilder timestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public TrialTableEntryPatientData build() {
        return new TrialTableEntryPatientData(this);
    }
}
