package de.dkfz.esr.kc_dto.trial.teapot.annotation;

/*-
 * #%L
 * Knowledge Worker
 * %%
 * Copyright (C) 2022 - 2023 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import com.google.gson.annotations.SerializedName;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.trial.kdb.annotation.AnnotationContact;

import java.util.Objects;

public class TeapotContact extends GsonClass {

    @SerializedName(value = "teapot.contact/name")
    private String name;
    @SerializedName(value = "teapot.contact/email")
    private String email;
    @SerializedName(value = "teapot.contact/phone")
    private String phone;
    @SerializedName(value = "teapot.contact/comment")
    private String comment;

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getComment() {
        return comment;
    }

    public AnnotationContact buildAnnotationContact() {
        return new AnnotationContact(this.name, this.email, this.phone, this.comment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.email, this.phone, this.comment);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotContact)) {
            return false;
        }
        TeapotContact contact = (TeapotContact) obj;
        return contact.hashCode() == this.hashCode();
    }
}
