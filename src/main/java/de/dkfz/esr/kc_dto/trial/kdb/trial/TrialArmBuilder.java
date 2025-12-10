package de.dkfz.esr.kc_dto.trial.kdb.trial;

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

import java.util.Collection;

public class TrialArmBuilder {

    String type;
    String name;
    Collection<Therapy> therapies;

    public TrialArmBuilder type(String type) {
        this.type = type;
        return this;
    }

    public TrialArmBuilder name(String name) {
        this.name = name;
        return this;
    }

    public TrialArmBuilder therapies(Collection<Therapy> therapies) {
        this.therapies = therapies;
        return this;
    }

    public TrialArm build() {
        return new TrialArm(this);
    }
}
