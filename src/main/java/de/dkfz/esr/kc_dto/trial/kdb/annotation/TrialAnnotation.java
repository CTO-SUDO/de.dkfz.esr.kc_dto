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

import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.arm.AnnotationTrialArm;
import de.dkfz.esr.kc_dto.trial.kdb.trial.Location;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class TrialAnnotation extends GsonClass {

    private String acronym;
    private String title;
    private Collection<String> phases;
    private Collection<AnnotationTrialArm> trialArms;
    private Collection<AnnotationContact> contacts;
    private Collection<Location> locations;

    public TrialAnnotation() {
        // empty constructor required for jackson deserialization to work properly
    }

    TrialAnnotation(TrialAnnotationBuilder builder) {
        setAcronym(builder.acronym);
        setTitle(builder.title);
        setPhases(builder.phases);
        setTrialArms(builder.trialArms);
        setContacts(builder.contacts);
        setLocations(builder.locations);
    }

    public static TrialAnnotationBuilder builder() {
        return new TrialAnnotationBuilder();
    }

    public String getAcronym() {
        return Objects.nonNull(this.acronym) ? this.acronym : "-";
    }

    public void setAcronym(String acronym) {
        this.acronym = acronym;
    }

    public String getTitle() {
        return Objects.nonNull(this.title) ? this.title : "-";
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Collection<String> getPhases() {
        return phases;
    }

    public void setPhases(Collection<String> phases) {
        this.phases = phases;
    }

    public Collection<AnnotationTrialArm> getTrialArms() {
        return trialArms;
    }

    public void setTrialArms(Collection<AnnotationTrialArm> trialArms) {
        this.trialArms = trialArms;
    }

    public Collection<AnnotationContact> getContacts() {
        return contacts;
    }

    public void setContacts(
            Collection<AnnotationContact> contacts) {
        this.contacts = contacts;
    }

    public Collection<Location> getLocations() {
        return locations;
    }

    public void setLocations(Collection<Location> locations) {
        this.locations = locations;
    }

    public String transformPhases() {
        return Objects.nonNull(this.phases) && !this.phases.isEmpty()
                ? this.phases.stream().sorted().collect(Collectors.joining(" / "))
                : "-";
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.acronym, this.title,
                Optional.ofNullable(this.phases).orElseGet(ArrayList::new),
                Optional.ofNullable(this.trialArms).orElseGet(ArrayList::new),
                Optional.ofNullable(this.contacts).orElseGet(ArrayList::new),
                Optional.ofNullable(this.locations).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialAnnotation)) {
            return false;
        }
        TrialAnnotation trialAnnotation = (TrialAnnotation) obj;
        return trialAnnotation.hashCode() == this.hashCode();
    }
}
