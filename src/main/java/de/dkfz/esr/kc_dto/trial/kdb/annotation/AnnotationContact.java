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

import de.dkfz.esr.kc_dto.trial.kdb.trial.Contact;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AnnotationContact extends Contact {

    private String comment;

    public AnnotationContact() {
        // empty constructor required for jackson deserialization to work properly
    }

    public AnnotationContact(String name, String email, String phone, String comment) {
        super(name, email, phone);
        this.comment = comment;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public int hashCode() {
        return super.hashCode() * 42 + Objects.hash(this.comment);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnnotationContact)) {
            return false;
        }
        AnnotationContact contact = (AnnotationContact) obj;
        return contact.hashCode() == this.hashCode();
    }

    @Override
    public String toString() {
        return Stream.of(super.toString(), this.comment)
                .filter(s -> Objects.nonNull(s) && !s.isEmpty())
                .collect(Collectors.joining("\n"))
                .replaceAll("\n-", "");
    }

    public String toStringHtml() {
        return toString().replaceAll("\n", "<br/>");
    }
}
