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

public class TrialDataBuilder extends GsonClass {

    Trial trial;
    TrialAnnotation annotation;

    TrialDataBuilder() {
    }

    public TrialDataBuilder trial(Trial trial) {
        this.trial = trial;
        return this;
    }

    public TrialDataBuilder annotation(TrialAnnotation annotation) {
        this.annotation = annotation;
        return this;
    }

    public TrialData build() {
        return new TrialData(this);
    }
}
