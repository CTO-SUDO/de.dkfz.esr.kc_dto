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

public class TeapotTherapy extends GsonClass {

    @SerializedName(value = "teapot/type")
    private String type;
    @SerializedName(value = "podest.drugs/id")
    private String podestId;

    public String getType() {
        return type;
    }

    public String getPodestId() {
        return podestId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.podestId);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotTherapy)) {
            return false;
        }
        TeapotTherapy therapy = (TeapotTherapy) obj;
        return therapy.hashCode() == this.hashCode();
    }
}
