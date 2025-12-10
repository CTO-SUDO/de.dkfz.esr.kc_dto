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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TrialArm extends GsonClass {

    public static TrialArmBuilder builder() {
        return new TrialArmBuilder();
    }

    private String type;
    private String name;
    private Collection<Therapy> therapies;

    public TrialArm() {
        // empty constructor required for jackson deserialization to work properly
    }

    TrialArm(TrialArmBuilder builder) {
        setType(builder.type);
        setName(builder.name);
        setTherapies(builder.therapies);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Collection<Therapy> getTherapies() {
        return therapies;
    }

    public void setTherapies(Collection<Therapy> therapies) {
        this.therapies = therapies;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.name, Optional.ofNullable(this.therapies).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialArm)) {
            return false;
        }
        TrialArm trialArm = (TrialArm) obj;
        return trialArm.hashCode() == this.hashCode();
    }

    @Override
    public String toString() {
        String name = Optional.ofNullable(this.name).orElse("-");
        String type = Optional.ofNullable(this.type).orElse("-");
        return String.format("%s (%s)", name, type);
    }
}
