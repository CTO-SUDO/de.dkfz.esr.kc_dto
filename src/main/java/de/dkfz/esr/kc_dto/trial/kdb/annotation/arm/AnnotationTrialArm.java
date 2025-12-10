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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

public class AnnotationTrialArm extends GsonClass {

    private String name;
    private Collection<EligibilityCriterion> excludes;
    private Collection<EligibilityCriterion> includes;
    private Collection<AnnotationTherapy> therapy;

    public AnnotationTrialArm() {
        // empty constructor required for jackson deserialization to work properly
    }

    AnnotationTrialArm(AnnotationTrialArmBuilder builder) {
        this.setName(builder.name);
        this.setExcludes(builder.excludes);
        this.setIncludes(builder.includes);
        this.setTherapy(builder.therapy);
    }

    public static AnnotationTrialArmBuilder builder() {
        return new AnnotationTrialArmBuilder();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Collection<EligibilityCriterion> getExcludes() {
        return excludes;
    }

    public void setExcludes(Collection<EligibilityCriterion> excludes) {
        this.excludes = excludes;
    }

    public Collection<EligibilityCriterion> getIncludes() {
        return includes;
    }

    public void setIncludes(Collection<EligibilityCriterion> includes) {
        this.includes = includes;
    }

    public Collection<AnnotationTherapy> getTherapy() {
        return therapy;
    }

    public void setTherapy(Collection<AnnotationTherapy> therapy) {
        this.therapy = therapy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, Optional.ofNullable(this.excludes).orElseGet(ArrayList::new),
                Optional.ofNullable(this.includes).orElseGet(ArrayList::new),
                Optional.ofNullable(this.therapy).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnnotationTrialArm)) {
            return false;
        }
        AnnotationTrialArm trialArm = (AnnotationTrialArm) obj;
        return trialArm.hashCode() == this.hashCode();
    }
}
