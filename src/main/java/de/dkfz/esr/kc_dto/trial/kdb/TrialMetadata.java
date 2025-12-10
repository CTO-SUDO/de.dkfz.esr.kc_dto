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

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.JsonElement;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.JsonObjectDeserializer;
import de.dkfz.esr.json_library.datetransformer.JsonObjectSerializer;
import de.dkfz.esr.json_library.datetransformer.OffsetDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.OffsetDateTimeSerializer;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

public class TrialMetadata extends GsonClass {

    public static TrialMetadataBuilder builder() {
        return new TrialMetadataBuilder();
    }

    private UUID id;
    private String knowledgeBase;
    private String studyRegistry;
    private String registryId;
    @JsonSerialize(using = JsonObjectSerializer.class)
    @JsonDeserialize(using = JsonObjectDeserializer.class)
    private JsonElement trial;
    @JsonSerialize(using = JsonObjectSerializer.class)
    @JsonDeserialize(using = JsonObjectDeserializer.class)
    private JsonElement annotation;
    @JsonSerialize(using = OffsetDateTimeSerializer.class)
    @JsonDeserialize(using = OffsetDateTimeDeserializer.class)
    private OffsetDateTime annotationTimestamp;
    private String user;
    @JsonSerialize(using = OffsetDateTimeSerializer.class)
    @JsonDeserialize(using = OffsetDateTimeDeserializer.class)
    private OffsetDateTime timestamp;
    private Integer version;

    public TrialMetadata() {
        // empty constructor required for jackson deserialization to work properly
    }

    TrialMetadata(TrialMetadataBuilder builder) {
        setId(builder.id);
        setKnowledgeBase(builder.knowledgeBase);
        setStudyRegistry(builder.studyRegistry);
        setRegistryId(builder.registryId);
        setTrial(builder.trial);
        setAnnotation(builder.annotation);
        setAnnotationTimestamp(builder.annotationTimestamp);
        setUser(builder.user);
        setTimestamp(builder.timestamp);
        setVersion(builder.version);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getKnowledgeBase() {
        return knowledgeBase;
    }

    public void setKnowledgeBase(String knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
    }

    public String getStudyRegistry() {
        return studyRegistry;
    }

    public void setStudyRegistry(String studyRegistry) {
        this.studyRegistry = studyRegistry;
    }

    public String getRegistryId() {
        return registryId;
    }

    public void setRegistryId(String registryId) {
        this.registryId = registryId;
    }

    public JsonElement getTrial() {
        return trial;
    }

    public void setTrial(JsonElement trial) {
        this.trial = trial;
    }

    public JsonElement getAnnotation() {
        return annotation;
    }

    public void setAnnotation(JsonElement annotation) {
        this.annotation = annotation;
    }

    public OffsetDateTime getAnnotationTimestamp() {
        return annotationTimestamp;
    }

    public void setAnnotationTimestamp(OffsetDateTime annotationTimestamp) {
        this.annotationTimestamp = annotationTimestamp;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.knowledgeBase, this.studyRegistry, this.registryId,
                this.annotationTimestamp, this.user, this.version, this.timestamp);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialMetadata)) {
            return false;
        }
        TrialMetadata trialMetadata = (TrialMetadata) obj;
        return trialMetadata.hashCode() == this.hashCode();
    }
}
