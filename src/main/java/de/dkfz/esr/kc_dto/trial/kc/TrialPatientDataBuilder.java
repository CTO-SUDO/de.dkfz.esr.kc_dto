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

import de.dkfz.esr.kc_dto.enums.trial.TrialQueryTypeEnum;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.AnnotationTrialArm;

import java.time.OffsetDateTime;
import java.util.UUID;

public class TrialPatientDataBuilder {

    UUID id;
    String pid;
    String sample;
    TrialQueryTypeEnum type;
    String knowledgeBase;
    AnnotationTrialArm matchingTrialArm;
    Boolean isSelected;
    OffsetDateTime timestamp;

    public TrialPatientDataBuilder id(UUID id) {
        this.id = id;
        return this;
    }

    public TrialPatientDataBuilder pid(String pid) {
        this.pid = pid;
        return this;
    }

    public TrialPatientDataBuilder sample(String sample) {
        this.sample = sample;
        return this;
    }

    public TrialPatientDataBuilder type(TrialQueryTypeEnum type) {
        this.type = type;
        return this;
    }

    public TrialPatientDataBuilder knowledgeBase(String knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
        return this;
    }

    public TrialPatientDataBuilder matchingTrialArm(AnnotationTrialArm matchingTrialArm) {
        this.matchingTrialArm = matchingTrialArm;
        return this;
    }

    public TrialPatientDataBuilder isSelected(Boolean isSelected) {
        this.isSelected = isSelected;
        return this;
    }

    public TrialPatientDataBuilder timestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public TrialPatientData build() {
        return new TrialPatientData(this);
    }
}
