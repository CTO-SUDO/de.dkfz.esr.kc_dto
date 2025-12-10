package de.dkfz.esr.kc_dto.trial.kdb;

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

import java.util.Objects;
import java.util.UUID;

public class TrialInfo extends GsonClass {

    private UUID id;
    private Integer version;

    public TrialInfo() {
        // empty constructor required for jackson deserialization to work properly
    }

    public TrialInfo(UUID id, Integer version) {
        this.id = id;
        this.version = version;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.version);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialInfo)) {
            return false;
        }
        TrialInfo trialInfo = (TrialInfo) obj;
        return trialInfo.hashCode() == this.hashCode();
    }
}
