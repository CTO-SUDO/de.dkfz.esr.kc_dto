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
import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Location extends GsonClass implements Comparable<Location> {

    private String zip;
    private String city;
    private String status;
    private String country;
    private String facility;
    private Collection<Contact> contacts;

    public Location() {
        // empty constructor required for jackson deserialization to work properly
    }

    public Location(String zip, String city, String status, String country,
                    String facility) {
        this.zip = zip;
        this.city = city;
        this.status = status;
        this.country = country;
        this.facility = facility;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getFacility() {
        return facility;
    }

    public void setFacility(String facility) {
        this.facility = facility;
    }

    public Collection<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(Collection<Contact> contacts) {
        this.contacts = contacts;
    }

    @Override
    public int compareTo(Location location) {
        return Comparator
                .comparing(Location::getCountry)
                .thenComparing(Location::getCity)
                .compare(this, location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.zip, this.city, this.status, this.country, this.facility,
                Optional.ofNullable(this.contacts).orElseGet(ArrayList::new));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Location)) {
            return false;
        }
        Location location = (Location) obj;
        return location.hashCode() == this.hashCode();
    }

    @Override
    public String toString() {
        String location = Stream.of(this.zip, this.city, this.country)
                .filter(s -> Objects.nonNull(s) && !s.isEmpty())
                .collect(Collectors.joining(", "));
        return Stream.of(location, this.status, this.facility)
                .filter(s -> Objects.nonNull(s) && !s.isEmpty())
                .collect(Collectors.joining("\n"))
                .replaceAll("/ID#.*$", "")
                .replaceAll("\n\n", "\n");
    }

    public String toStringHtml() {
        return toString().replaceAll("\n", "<br/>");
    }

    public String transformContactsHtml() {
        return transformContacts().replaceAll("\n", "<br/>");
    }

    public String transformContacts() {
        return this.contacts.stream()
                .map(contact -> contact.toString()
                        .replaceAll("\n", "<br/>"))
                .collect(Collectors.joining("\n"));
    }
}
