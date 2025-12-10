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

public class TeapotLocation extends GsonClass {

    @SerializedName(value = "teapot.facilities/zip-code")
    private String zip;
    @SerializedName(value = "teapot.facilities/city")
    private String city;
    @SerializedName(value = "teapot.facilities/country")
    private String country;
    @SerializedName(value = "teapot.facilities/name")
    private String facility;

    public String getZip() {
        return zip;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getFacility() {
        return facility;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.zip, this.city, this.country, this.facility);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotLocation)) {
            return false;
        }
        TeapotLocation location = (TeapotLocation) obj;
        return location.hashCode() == this.hashCode();
    }
}
