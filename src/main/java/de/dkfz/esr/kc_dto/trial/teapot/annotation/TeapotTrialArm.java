package de.dkfz.esr.kc_dto.trial.teapot.annotation;

/*-
 * #%L
 * Knowledge Worker
 * %%
 * Copyright (C) 2022 - 2023 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import com.google.gson.annotations.SerializedName;
import de.dkfz.esr.json_library.GsonClass;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

public class TeapotTrialArm extends GsonClass {

    @SerializedName(value = "teapot.arm/name")
    private String name;
    @SerializedName(value = "teapot.arm/includes")
    private Collection<TeapotEligibilityCriteria> inclusionCriteria;
    @SerializedName(value = "teapot.arm/excludes")
    private Collection<TeapotEligibilityCriteria> exclusionCriteria;
    @SerializedName(value = "teapot.arm/has-therapy")
    private Collection<TeapotTherapy> therapy;

    public String getName() {
        return name;
    }

    public Collection<TeapotEligibilityCriteria> getInclusionCriteria() {
        return inclusionCriteria;
    }

    public Collection<TeapotEligibilityCriteria> getExclusionCriteria() {
        return exclusionCriteria;
    }

    public Collection<TeapotTherapy> getTherapy() {
        return therapy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, Optional.ofNullable(this.inclusionCriteria).orElseGet(ArrayList::new),
                Optional.ofNullable(this.exclusionCriteria).orElseGet(ArrayList::new),
                Optional.ofNullable(this.therapy).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotTrialArm)) {
            return false;
        }
        TeapotTrialArm trialArm = (TeapotTrialArm) obj;
        return trialArm.hashCode() == this.hashCode();
    }
}
