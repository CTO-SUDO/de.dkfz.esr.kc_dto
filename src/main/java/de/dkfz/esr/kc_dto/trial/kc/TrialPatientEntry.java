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
import de.dkfz.esr.kc_dto.trial.kdb.annotation.TrialAnnotation;
import de.dkfz.esr.kc_dto.trial.kdb.trial.Trial;

import java.util.Objects;

public class TrialPatientEntry extends GsonClass {

    private TrialPatientData trialPatientData;
    private Trial trial;
    private TrialAnnotation trialAnnotation;

    public TrialPatientEntry() {
        // empty constructor required for jackson deserialization to work properly
    }

    public TrialPatientEntry(
            TrialPatientData trialPatientData, Trial trial, TrialAnnotation trialAnnotation) {
        this.trialPatientData = trialPatientData;
        this.trial = trial;
        this.trialAnnotation = trialAnnotation;
    }

    public TrialPatientData getTrialPatientData() {
        return trialPatientData;
    }

    public void setTrialPatientData(TrialPatientData trialPatientData) {
        this.trialPatientData = trialPatientData;
    }

    public Trial getTrialData() {
        return trial;
    }

    public void setTrialData(Trial trial) {
        this.trial = trial;
    }

    public TrialAnnotation getTrialAnnotation() {
        return trialAnnotation;
    }

    public void setTrialAnnotation(TrialAnnotation trialAnnotation) {
        this.trialAnnotation = trialAnnotation;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.trialPatientData, this.trial, this.trialAnnotation);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialPatientEntry)) {
            return false;
        }
        TrialPatientEntry trialPatientEntry = (TrialPatientEntry) obj;
        return trialPatientEntry.hashCode() == this.hashCode();
    }
}
