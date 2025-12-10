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

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

public class TrialRecommendation extends GsonClass {

    public static TrialRecommendationBuilder builder() {
        return new TrialRecommendationBuilder();
    }

    private UUID trialId;
    private Integer trialVersion;
    private UUID recommendationId;
    @JsonSerialize(using = OffsetDateTimeSerializer.class)
    @JsonDeserialize(using = OffsetDateTimeDeserializer.class)
    private OffsetDateTime timestamp;

    public TrialRecommendation() {
        // empty constructor required for jackson deserialization to work properly
    }

    TrialRecommendation(TrialRecommendationBuilder builder) {
        setTrialId(builder.trialId);
        setTrialVersion(builder.trialVersion);
        setRecommendationId(builder.recommendationId);
        setTimestamp(builder.timestamp);
    }

    public UUID getTrialId() {
        return trialId;
    }

    public void setTrialId(UUID trialId) {
        this.trialId = trialId;
    }

    public Integer getTrialVersion() {
        return trialVersion;
    }

    public void setTrialVersion(Integer trialVersion) {
        this.trialVersion = trialVersion;
    }

    public UUID getRecommendationId() {
        return recommendationId;
    }

    public void setRecommendationId(UUID recommendationId) {
        this.recommendationId = recommendationId;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.trialId, this.trialVersion, this.recommendationId);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialRecommendation)) {
            return false;
        }
        TrialRecommendation trialRecommendation = (TrialRecommendation) obj;
        return trialRecommendation.hashCode() == this.hashCode();
    }
}
