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

public class TeapotAnnotation extends GsonClass {

    @SerializedName(value = "teapot.trial/id")
    private String id;
    @SerializedName(value = "teapot.trial/has-arm")
    private Collection<TeapotTrialArm> trialArms;
    @SerializedName(value = "teapot.annotation/phases")
    private Collection<String> phases;
    @SerializedName(value = "teapot.annotation/akronym")
    private String acronym;
    @SerializedName(value = "teapot.trial/has-contacts")
    private Collection<TeapotContact> contacts;
    @SerializedName(value = "teapot.trial/has-location")
    private Collection<TeapotLocationMeta> locations;
    @SerializedName(value = "teapot.annotation/kurztitel")
    private String titleShort;

    public String getId() {
        return id;
    }

    public Collection<TeapotTrialArm> getTrialArms() {
        return trialArms;
    }

    public Collection<String> getPhases() {
        return phases;
    }

    public String getAcronym() {
        return acronym;
    }

    public Collection<TeapotContact> getContacts() {
        return contacts;
    }

    public Collection<TeapotLocationMeta> getLocations() {
        return locations;
    }

    public String getTitleShort() {
        return titleShort;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, Optional.ofNullable(this.trialArms).orElseGet(ArrayList::new),
                Optional.ofNullable(this.phases).orElseGet(ArrayList::new), this.acronym,
                Optional.ofNullable(this.contacts).orElseGet(ArrayList::new),
                Optional.ofNullable(this.locations).orElseGet(ArrayList::new), this.titleShort);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotAnnotation)) {
            return false;
        }
        TeapotAnnotation annotation = (TeapotAnnotation) obj;
        return annotation.hashCode() == this.hashCode();
    }
}
