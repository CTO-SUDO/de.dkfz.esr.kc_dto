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

import de.dkfz.esr.json_library.GsonClass;

import java.util.*;

public class Trial extends GsonClass {

    public static TrialBuilder builder() {
        return new TrialBuilder();
    }

    private UUID databaseId;
    private Integer databaseVersion;
    private String studyRegistry;
    private String registryId;
    private String titleShort;
    private String titleOfficial;
    private String acronym;
    private Collection<String> phases;
    private String recruitingStatus;
    private String description;
    private String descriptionDetailed;
    private String eligibilityCriteria;
    private Collection<TrialArm> trialArms;
    private Collection<Location> locations;
    private Collection<Contact> generalContacts;

    public Trial() {
        // empty constructor required for jackson deserialization to work properly
    }

    Trial(TrialBuilder builder) {
        setDatabaseId(builder.databaseId);
        setDatabaseVersion(builder.databaseVersion);
        setStudyRegistry(builder.studyRegistry);
        setRegistryId(builder.registryId);
        setTitleShort(builder.titleShort);
        setTitleOfficial(builder.titleOfficial);
        setAcronym(builder.acronym);
        setPhases(builder.phases);
        setRecruitingStatus(builder.recruitingStatus);
        setDescription(builder.description);
        setDescriptionDetailed(builder.descriptionDetailed);
        setEligibilityCriteria(builder.eligibilityCriteria);
        setTrialArms(builder.trialArms);
        setLocations(builder.locations);
        setGeneralContacts(builder.generalContacts);
    }

    public UUID getDatabaseId() {
        return databaseId;
    }

    public void setDatabaseId(UUID databaseId) {
        this.databaseId = databaseId;
    }

    public Integer getDatabaseVersion() {
        return databaseVersion;
    }

    public void setDatabaseVersion(Integer databaseVersion) {
        this.databaseVersion = databaseVersion;
    }

    public String getStudyRegistry() {
        return studyRegistry;
    }

    public void setStudyRegistry(String studyRegistry) {
        this.studyRegistry = studyRegistry;
    }

    public String getRegistryId() {
        return registryId;
    }

    public void setRegistryId(String registryId) {
        this.registryId = registryId;
    }

    public String getTitleShort() {
        return titleShort;
    }

    public void setTitleShort(String titleShort) {
        this.titleShort = titleShort;
    }

    public String getTitleOfficial() {
        return titleOfficial;
    }

    public void setTitleOfficial(String titleOfficial) {
        this.titleOfficial = titleOfficial;
    }

    public String getAcronym() {
        return acronym;
    }

    public void setAcronym(String acronym) {
        this.acronym = acronym;
    }

    public Collection<String> getPhases() {
        return phases;
    }

    public void setPhases(Collection<String> phases) {
        this.phases = phases;
    }

    public String getRecruitingStatus() {
        return recruitingStatus;
    }

    public void setRecruitingStatus(String recruitingStatus) {
        this.recruitingStatus = recruitingStatus;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescriptionDetailed() {
        return descriptionDetailed;
    }

    public void setDescriptionDetailed(String descriptionDetailed) {
        this.descriptionDetailed = descriptionDetailed;
    }

    public String getEligibilityCriteria() {
        return eligibilityCriteria;
    }

    public String getEligibilityCriteriaHtml() {
        return eligibilityCriteria.replaceAll("\n", "<br/>");
    }

    public void setEligibilityCriteria(String eligibilityCriteria) {
        this.eligibilityCriteria = eligibilityCriteria;
    }

    public Collection<TrialArm> getTrialArms() {
        return trialArms;
    }

    public void setTrialArms(Collection<TrialArm> trialArms) {
        this.trialArms = trialArms;
    }

    public Collection<Location> getLocations() {
        return locations;
    }

    public void setLocations(Collection<Location> locations) {
        this.locations = locations;
    }

    public Collection<Contact> getGeneralContacts() {
        return generalContacts;
    }

    public void setGeneralContacts(Collection<Contact> generalContacts) {
        this.generalContacts = generalContacts;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.studyRegistry, this.registryId, this.titleShort, this.titleOfficial,
                this.acronym, Optional.ofNullable(this.phases).orElseGet(ArrayList::new),
                this.recruitingStatus, this.description, this.descriptionDetailed, this.eligibilityCriteria,
                Optional.ofNullable(this.trialArms).orElseGet(ArrayList::new),
                Optional.ofNullable(this.locations).orElseGet(ArrayList::new),
                Optional.ofNullable(this.generalContacts).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Trial)) {
            return false;
        }
        Trial trial = (Trial) obj;
        return trial.hashCode() == this.hashCode();
    }
}
