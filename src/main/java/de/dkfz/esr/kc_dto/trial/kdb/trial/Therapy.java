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

import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Therapy extends GsonClass {

    private String type;
    private String name;
    private String description;

    public Therapy() {
        // empty constructor required for jackson deserialization to work properly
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.name, this.description);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Therapy)) {
            return false;
        }
        Therapy therapy = (Therapy) obj;
        return therapy.hashCode() == this.hashCode();
    }

    @Override
    public String toString() {
        String name = Optional.ofNullable(this.name).orElse("-");
        String type = Optional.ofNullable(this.type).orElse("-");
        String line = String.format("%s (%s)", name, type);
        return Stream.of(line, this.description)
                .filter(Objects::nonNull)
                .collect(Collectors.joining("\n"));
    }

    public String toStringHtml() {
        return toString().replaceAll("\n", "<br/>");
    }
}
