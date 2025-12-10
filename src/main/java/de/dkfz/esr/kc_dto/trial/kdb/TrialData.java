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

import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.TrialAnnotation;
import de.dkfz.esr.kc_dto.trial.kdb.trial.Trial;

import java.util.Objects;

public class TrialData extends GsonClass {

    public static TrialDataBuilder builder() {
        return new TrialDataBuilder();
    }

    private Trial trial;
    private TrialAnnotation annotation;

    public TrialData() {
        // empty constructor required for jackson deserialization to work properly
    }

    TrialData(TrialDataBuilder builder) {
        setTrial(builder.trial);
        setAnnotation(builder.annotation);
    }

    public Trial getTrial() {
        return trial;
    }

    public void setTrial(Trial trial) {
        this.trial = trial;
    }

    public TrialAnnotation getAnnotation() {
        return annotation;
    }

    public void setAnnotation(TrialAnnotation annotation) {
        this.annotation = annotation;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.trial, this.annotation);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialData)) {
            return false;
        }
        TrialData trialData = (TrialData) obj;
        return trialData.hashCode() == this.hashCode();
    }
}
