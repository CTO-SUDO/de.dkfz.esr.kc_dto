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

import java.util.Collection;

public class AnnotationTrialArmBuilder {

    String name;
    Collection<EligibilityCriterion> excludes;
    Collection<EligibilityCriterion> includes;
    Collection<AnnotationTherapy> therapy;

    public AnnotationTrialArmBuilder name(String name) {
        this.name = name;
        return this;
    }

    public AnnotationTrialArmBuilder excludes(Collection<EligibilityCriterion> excludes) {
        this.excludes = excludes;
        return this;
    }

    public AnnotationTrialArmBuilder includes(Collection<EligibilityCriterion> includes) {
        this.includes = includes;
        return this;
    }

    public AnnotationTrialArmBuilder therapy(Collection<AnnotationTherapy> therapy) {
        this.therapy = therapy;
        return this;
    }

    public AnnotationTrialArm build() {
        return new AnnotationTrialArm(this);
    }
}
