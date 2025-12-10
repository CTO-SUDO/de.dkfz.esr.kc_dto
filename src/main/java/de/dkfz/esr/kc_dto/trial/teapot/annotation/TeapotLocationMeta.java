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
import de.dkfz.esr.kc_dto.trial.kdb.trial.Location;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

public class TeapotLocationMeta extends GsonClass {

    @SerializedName(value = "teapot/study-location")
    private TeapotLocation location;
    @SerializedName(value = "teapot.study-location/recruitment-status")
    private Collection<String> recruitmentStatus;

    public TeapotLocation getLocation() {
        return location;
    }

    public Collection<String> getRecruitmentStatus() {
        return recruitmentStatus;
    }

    public Location buildLocation() {
        return new Location(this.location.getZip(), this.location.getCity(), buildStatusString(),
                this.location.getCountry(), this.location.getFacility());
    }

    private String buildStatusString() {
        return Optional.ofNullable(this.recruitmentStatus)
                .map(status -> String.join(" / ", status))
                .orElse("");
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.location, Optional.ofNullable(this.recruitmentStatus).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotLocationMeta)) {
            return false;
        }
        TeapotLocationMeta meta = (TeapotLocationMeta) obj;
        return meta.hashCode() == this.hashCode();
    }
}
