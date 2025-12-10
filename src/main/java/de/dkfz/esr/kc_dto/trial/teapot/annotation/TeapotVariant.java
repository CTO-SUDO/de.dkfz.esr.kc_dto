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

import java.util.Objects;

public class TeapotVariant extends GsonClass {

    @SerializedName(value = "sequence-ontology/id", alternate = "id")
    private String bmsoId;
    @SerializedName(value = "teapot.gene.variant/option", alternate = "option")
    private String option;

    public String getBmsoId() {
        return bmsoId;
    }

    public String getOption() {
        return option;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.bmsoId, this.option);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotVariant)) {
            return false;
        }
        TeapotVariant variant = (TeapotVariant) obj;
        return variant.hashCode() == this.hashCode();
    }
}
