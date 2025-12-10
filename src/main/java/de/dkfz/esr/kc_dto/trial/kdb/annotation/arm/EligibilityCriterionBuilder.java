package de.dkfz.esr.kc_dto.trial.kdb.annotation.arm;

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

import de.dkfz.esr.kc_dto.enums.trial.TrialCriterionTypeEnum;
import de.dkfz.esr.kc_dto.enums.trial.TrialScoreTypeEnum;

public class EligibilityCriterionBuilder {

    TrialCriterionTypeEnum type;
    String diagnosis;
    String gene;
    String geneVariant;
    String geneVariantId;
    String option;
    TrialScoreTypeEnum scoreType;
    String score;
    Boolean isMatchingInclude = false;
    Boolean isMatchingExclude = false;

    public EligibilityCriterionBuilder type(TrialCriterionTypeEnum type) {
        this.type = type;
        return this;
    }

    public EligibilityCriterionBuilder diagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
        return this;
    }

    public EligibilityCriterionBuilder gene(String gene) {
        this.gene = gene;
        return this;
    }

    public EligibilityCriterionBuilder geneVariant(String geneVariant) {
        this.geneVariant = geneVariant;
        return this;
    }

    public EligibilityCriterionBuilder geneVariantId(String geneVariantId) {
        this.geneVariantId = geneVariantId;
        return this;
    }

    public EligibilityCriterionBuilder option(String proteinAlteration) {
        this.option = proteinAlteration;
        return this;
    }

    public EligibilityCriterionBuilder scoreType(TrialScoreTypeEnum scoreType) {
        this.scoreType = scoreType;
        return this;
    }

    public EligibilityCriterionBuilder score(String score) {
        this.score = score;
        return this;
    }

    public EligibilityCriterionBuilder isMatchingInclude(Boolean isInclude) {
        this.isMatchingInclude = isInclude;
        return this;
    }

    public EligibilityCriterionBuilder isMatchingExclude(Boolean isExclude) {
        this.isMatchingExclude = isExclude;
        return this;
    }

    public EligibilityCriterion build() {
        return new EligibilityCriterion(this);
    }
}
