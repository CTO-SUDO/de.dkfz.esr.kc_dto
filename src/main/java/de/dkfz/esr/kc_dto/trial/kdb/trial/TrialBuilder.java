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
import java.util.UUID;

public class TrialBuilder {

    UUID databaseId;
    Integer databaseVersion;
    String studyRegistry;
    String registryId;
    String titleShort;
    String titleOfficial;
    String acronym;
    Collection<String> phases;
    String recruitingStatus;
    String description;
    String descriptionDetailed;
    String eligibilityCriteria;
    Collection<TrialArm> trialArms;
    Collection<Location> locations;
    Collection<Contact> generalContacts;

    public TrialBuilder databaseId(UUID databaseId) {
        this.databaseId = databaseId;
        return this;
    }

    public TrialBuilder databaseVersion(Integer databaseVersion) {
        this.databaseVersion = databaseVersion;
        return this;
    }

    public TrialBuilder studyRegistry(String studyRegistry) {
        this.studyRegistry = studyRegistry;
        return this;
    }

    public TrialBuilder registryId(String registryId) {
        this.registryId = registryId;
        return this;
    }

    public TrialBuilder titleShort(String titleShort) {
        this.titleShort = titleShort;
        return this;
    }

    public TrialBuilder titleOfficial(String titleOfficial) {
        this.titleOfficial = titleOfficial;
        return this;
    }

    public TrialBuilder acronym(String acronym) {
        this.acronym = acronym;
        return this;
    }

    public TrialBuilder phases(Collection<String> phase) {
        this.phases = phase;
        return this;
    }

    public TrialBuilder recruitingStatus(String recruitingStatus) {
        this.recruitingStatus = recruitingStatus;
        return this;
    }

    public TrialBuilder description(String description) {
        this.description = description;
        return this;
    }

    public TrialBuilder descriptionDetailed(String descriptionDetailed) {
        this.descriptionDetailed = descriptionDetailed;
        return this;
    }

    public TrialBuilder eligibilityCriteria(String eligibilityCriteria) {
        this.eligibilityCriteria = eligibilityCriteria;
        return this;
    }

    public TrialBuilder trialArms(Collection<TrialArm> trialArms) {
        this.trialArms = trialArms;
        return this;
    }

    public TrialBuilder locations(Collection<Location> locations) {
        this.locations = locations;
        return this;
    }

    public TrialBuilder generalContacts(Collection<Contact> contacts) {
        this.generalContacts = contacts;
        return this;
    }

    public Trial build() {
        return new Trial(this);
    }
}
