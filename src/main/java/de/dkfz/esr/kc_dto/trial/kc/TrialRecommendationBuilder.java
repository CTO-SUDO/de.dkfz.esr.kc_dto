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

import de.dkfz.esr.json_library.GsonClass;

import java.time.OffsetDateTime;
import java.util.UUID;

public class TrialRecommendationBuilder extends GsonClass {

    UUID trialId;
    Integer trialVersion;
    UUID recommendationId;
    OffsetDateTime timestamp;

    public TrialRecommendationBuilder trialId(UUID trialId) {
        this.trialId = trialId;
        return this;
    }

    public TrialRecommendationBuilder trialVersion(Integer trialVersion) {
        this.trialVersion = trialVersion;
        return this;
    }

    public TrialRecommendationBuilder recommendationId(UUID recommendationId) {
        this.recommendationId = recommendationId;
        return this;
    }

    public TrialRecommendationBuilder timestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public TrialRecommendation build() {
        return new TrialRecommendation(this);
    }
}
