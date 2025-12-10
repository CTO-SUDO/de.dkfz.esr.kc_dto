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

public class TeapotEligibilityCriteria extends GsonClass {

    @SerializedName(value = "teapot/traits", alternate = "traits")
    private Collection<TeapotEligibilityCriterion> traits;

    public Collection<TeapotEligibilityCriterion> getTraits() {
        return traits;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Optional.ofNullable(this.traits).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotEligibilityCriteria)) {
            return false;
        }
        TeapotEligibilityCriteria criteria = (TeapotEligibilityCriteria) obj;
        return criteria.hashCode() == this.hashCode();
    }
}
