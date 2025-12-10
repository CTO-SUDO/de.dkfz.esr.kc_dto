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

public class AnnotationTherapyBuilder {

    String type;
    String podestId;

    public AnnotationTherapyBuilder type(String type) {
        this.type = type;
        return this;
    }

    public AnnotationTherapyBuilder podestId(String podestId) {
        this.podestId = podestId;
        return this;
    }

    public AnnotationTherapy build() {
        return new AnnotationTherapy(this);
    }
}
