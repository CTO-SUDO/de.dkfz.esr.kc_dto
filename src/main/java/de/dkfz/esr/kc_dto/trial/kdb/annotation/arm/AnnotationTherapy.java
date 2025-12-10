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

import java.util.Objects;
import java.util.Optional;

public class AnnotationTherapy extends GsonClass {

    private String type;
    private String podestId;

    public AnnotationTherapy() {
        // empty constructor required for jackson deserialization to work properly
    }

    AnnotationTherapy(AnnotationTherapyBuilder builder) {
        setType(builder.type);
        setPodestId(builder.podestId);
    }

    public static AnnotationTherapyBuilder builder() {
        return new AnnotationTherapyBuilder();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPodestId() {
        return podestId;
    }

    public void setPodestId(String podestId) {
        this.podestId = podestId;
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
        if (!(obj instanceof AnnotationTherapy)) {
            return false;
        }
        AnnotationTherapy therapy = (AnnotationTherapy) obj;
        return therapy.hashCode() == this.hashCode();
    }

    @Override
    public String toString() {
        return Optional.ofNullable(this.podestId).orElse("-");
    }
}
