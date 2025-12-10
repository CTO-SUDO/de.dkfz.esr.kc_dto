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
import de.dkfz.esr.kc_dto.trial.kdb.annotation.TrialAnnotation;
import de.dkfz.esr.kc_dto.trial.kdb.trial.Trial;

import java.util.Objects;

public class TrialTableEntry extends GsonClass {

    private TrialTableEntryPatientData patientData;
    private Trial trial;
    private TrialAnnotation annotation;

    public TrialTableEntry() {
        // empty constructor required for jackson deserialization to work properly
    }

    public TrialTableEntry(TrialTableEntryPatientData patientData, Trial trial, TrialAnnotation annotation) {
        this.patientData = patientData;
        this.trial = trial;
        this.annotation = annotation;
    }

    public TrialTableEntryPatientData getPatientData() {
        return patientData;
    }

    public void setPatientData(
            TrialTableEntryPatientData patientData) {
        this.patientData = patientData;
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
        return Objects.hash(this.trial.getRegistryId(), this.patientData.getMatchingTrialArm());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialTableEntry)) {
            return false;
        }
        TrialTableEntry tableEntry = (TrialTableEntry) obj;
        return tableEntry.hashCode() == this.hashCode();
    }
}
