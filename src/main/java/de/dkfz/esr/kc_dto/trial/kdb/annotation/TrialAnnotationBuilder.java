package de.dkfz.esr.kc_dto.trial.kdb.annotation;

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

import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.AnnotationTrialArm;
import de.dkfz.esr.kc_dto.trial.kdb.trial.Location;

import java.util.Collection;

public class TrialAnnotationBuilder {

    String acronym;
    String title;
    Collection<String> phases;
    Collection<AnnotationTrialArm> trialArms;
    Collection<AnnotationContact> contacts;
    Collection<Location> locations;

    public TrialAnnotationBuilder acronym(String acronym) {
        this.acronym = acronym;
        return this;
    }

    public TrialAnnotationBuilder title(String title) {
        this.title = title;
        return this;
    }

    public TrialAnnotationBuilder phases(Collection<String> phases) {
        this.phases = phases;
        return this;
    }

    public TrialAnnotationBuilder trialArms(Collection<AnnotationTrialArm> trialArms) {
        this.trialArms = trialArms;
        return this;
    }

    public TrialAnnotationBuilder contacts(Collection<AnnotationContact> generalContacts) {
        this.contacts = generalContacts;
        return this;
    }

    public TrialAnnotationBuilder locations(Collection<Location> locations) {
        this.locations = locations;
        return this;
    }

    public TrialAnnotation build() {
        return new TrialAnnotation(this);
    }
}
