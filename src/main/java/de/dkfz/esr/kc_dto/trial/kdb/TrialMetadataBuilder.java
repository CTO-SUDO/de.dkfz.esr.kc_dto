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

import com.google.gson.JsonElement;

import java.time.OffsetDateTime;
import java.util.UUID;

public class TrialMetadataBuilder {

    UUID id;
    String knowledgeBase;
    String studyRegistry;
    String registryId;
    JsonElement trial;
    JsonElement annotation;
    OffsetDateTime annotationTimestamp;
    String user;
    OffsetDateTime timestamp;
    Integer version;

    public TrialMetadataBuilder id(UUID id) {
        this.id = id;
        return this;
    }

    public TrialMetadataBuilder knowledgeBase(String knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
        return this;
    }

    public TrialMetadataBuilder studyRegistry(String studyRegistry) {
        this.studyRegistry = studyRegistry;
        return this;
    }

    public TrialMetadataBuilder registryId(String registryId) {
        this.registryId = registryId;
        return this;
    }

    public TrialMetadataBuilder trial(JsonElement trial) {
        this.trial = trial;
        return this;
    }

    public TrialMetadataBuilder annotation(JsonElement annotation) {
        this.annotation = annotation;
        return this;
    }

    public TrialMetadataBuilder annotationTimestamp(OffsetDateTime annotationTimestamp) {
        this.annotationTimestamp = annotationTimestamp;
        return this;
    }

    public TrialMetadataBuilder user(String user) {
        this.user = user;
        return this;
    }

    public TrialMetadataBuilder timestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public TrialMetadataBuilder version(Integer version) {
        this.version = version;
        return this;
    }

    public TrialMetadata build() {
        return new TrialMetadata(this);
    }
}
