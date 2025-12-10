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

import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.trial.TrialCriterionTypeEnum;
import de.dkfz.esr.kc_dto.enums.trial.TrialScoreTypeEnum;
import de.dkfz.esr.kc_dto.trial.teapot.annotation.TeapotEligibilityCriterion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EligibilityCriterion extends GsonClass {

    private TrialCriterionTypeEnum type;
    private String diagnosis;
    private String gene;
    private String geneVariant;
    private String geneVariantId;
    private String option;
    private TrialScoreTypeEnum scoreType;
    private String score;
    private Boolean isMatchingInclude;
    private Boolean isMatchingExclude;
    private Collection<String> samples;

    public EligibilityCriterion() {
        // empty constructor required for jackson deserialization to work properly
    }

    EligibilityCriterion(EligibilityCriterionBuilder builder) {
        setType(builder.type);
        setDiagnosis(builder.diagnosis);
        setGene(builder.gene);
        setGeneVariant(builder.geneVariant);
        setGeneVariantId(builder.geneVariantId);
        setOption(builder.option);
        setScoreType(builder.scoreType);
        setScore(builder.score);
        setMatchingInclude(builder.isMatchingInclude);
        setMatchingExclude(builder.isMatchingExclude);
        this.samples = new ArrayList<>();
    }

    public static EligibilityCriterionBuilder builder() {
        return new EligibilityCriterionBuilder();
    }

    public TrialCriterionTypeEnum getType() {
        return type;
    }

    public void setType(TrialCriterionTypeEnum type) {
        this.type = type;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getGene() {
        return gene;
    }

    public void setGene(String gene) {
        this.gene = gene;
    }

    public String getGeneVariant() {
        return geneVariant;
    }

    public void setGeneVariant(String geneVariant) {
        this.geneVariant = geneVariant;
    }

    public String getGeneVariantId() {
        return geneVariantId;
    }

    public void setGeneVariantId(String geneVariantId) {
        this.geneVariantId = geneVariantId;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public TrialScoreTypeEnum getScoreType() {
        return scoreType;
    }

    public void setScoreType(TrialScoreTypeEnum scoreType) {
        this.scoreType = scoreType;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public Boolean getMatchingInclude() {
        return isMatchingInclude;
    }

    public void setMatchingInclude(Boolean include) {
        isMatchingInclude = include;
    }

    public Boolean getMatchingExclude() {
        return isMatchingExclude;
    }

    public void setMatchingExclude(Boolean exclude) {
        isMatchingExclude = exclude;
    }

    public Collection<String> getSamples() {
        return samples;
    }

    public void setSamples(Collection<String> samples) {
        this.samples = samples;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.diagnosis, this.gene, this.geneVariant, this.geneVariantId, this.option,
                this.scoreType, this.score);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EligibilityCriterion)) {
            return false;
        }
        EligibilityCriterion ec = (EligibilityCriterion) obj;
        return ec.hashCode() == this.hashCode();
    }

    public boolean equalsTeapotCriterion(TeapotEligibilityCriterion criterion) {
        if (!this.type.toString().equals(criterion.getType())) {
            return false;
        }
        // diagnosis
        if (this.type.equals(TrialCriterionTypeEnum.DIAGNOSIS)) {
            return this.diagnosis.equals(criterion.getId());
        }
        // gene
        if (this.type.equals(TrialCriterionTypeEnum.GENE)) {
            return this.gene.equals(criterion.getId())
                    && this.geneVariantId.equals(criterion.getGeneVariant().getBmsoId())
                    && this.option.equals(criterion.getGeneVariant().getOption());
        }
        // score
        if (this.type.equals(TrialCriterionTypeEnum.SCORE)) {
            return this.scoreType.toString().equals(criterion.getId())
                    && this.score.equals(criterion.getScoreValue());
        }
        return false;
    }

    @Override
    public String toString() {
        if (Objects.isNull(this.type)) {
            return "";
        }
        if (this.type.equals(TrialCriterionTypeEnum.DIAGNOSIS)) {
            return getStringDiagnosis();
        }
        if (this.type.equals(TrialCriterionTypeEnum.GENE)) {
            return getStringGene();
        }
        if (this.type.equals(TrialCriterionTypeEnum.SCORE)) {
            return getStringScore();
        }
        return "";
    }

    private String getStringDiagnosis() {
        return Optional.ofNullable(this.diagnosis)
                .map(d -> d.concat(getStringSamples()))
                .orElse("");
    }

    private String getStringGene() {
        return Stream.of(this.gene, this.geneVariant, this.option)
                .filter(Objects::nonNull)
                .collect(Collectors.joining(" / "))
                .concat(getStringSamples());
    }

    private String getStringScore() {
        return Stream.of(this.scoreType, this.score)
                .filter(Objects::nonNull)
                .map(Object::toString)
                .collect(Collectors.joining(" / "))
                .concat(getStringSamples());
    }

    private String getStringSamples() {
        return Objects.nonNull(this.samples) && !this.samples.isEmpty()
                ? String.format(" (%s)", shortenSamples())
                : "";
    }

    private String shortenSamples() {
        return this.samples.stream()
                .map(this::shortenSampleId)
                .collect(Collectors.joining(", "));
    }

    private String shortenSampleId(String sampleId) {
        if (sampleId != null && sampleId.contains("-") && sampleId.split("-").length == 4) {
            return sampleId.split("-")[2] + "-" + sampleId.split("-")[3];
        } else {
            return sampleId;
        }
    }
}
