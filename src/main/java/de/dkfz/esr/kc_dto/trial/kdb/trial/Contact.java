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
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Contact extends GsonClass {

    private String name;
    private String email;
    private String phone;

    public Contact() {
        // empty constructor required for jackson deserialization to work properly
    }

    public Contact(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.email, this.phone);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Contact)) {
            return false;
        }
        Contact contact = (Contact) obj;
        return contact.hashCode() == this.hashCode();
    }

    @Override
    public String toString() {
        return Stream.of(this.name, this.email, this.phone)
                .filter(s -> Objects.nonNull(s) && !s.isEmpty())
                .collect(Collectors.joining("\n"))
                .replaceAll("\n-", "");
    }

    public String toStringHtml() {
        return toString().replaceAll("\n", "<br/>");
    }
}
