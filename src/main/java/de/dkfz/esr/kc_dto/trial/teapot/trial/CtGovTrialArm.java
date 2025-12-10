package de.dkfz.esr.kc_dto.trial.teapot.trial;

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

import com.google.gson.annotations.SerializedName;
import de.dkfz.esr.json_library.GsonClass;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

public class CtGovTrialArm extends GsonClass {

    private String type;
    private String label;
    @SerializedName(value = "intervention-names")
    private Collection<String> interventionNames;

    public String getType() {
        return type;
    }

    public String getLabel() {
        return label;
    }

    public Collection<String> getInterventionNames() {
        return interventionNames;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.label, Optional.ofNullable(this.interventionNames).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CtGovTrialArm)) {
            return false;
        }
        CtGovTrialArm trialArm = (CtGovTrialArm) obj;
        return trialArm.hashCode() == this.hashCode();
    }
}
