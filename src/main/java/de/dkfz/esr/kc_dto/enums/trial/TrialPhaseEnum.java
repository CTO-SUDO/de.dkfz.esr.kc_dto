package de.dkfz.esr.kc_dto.enums.trial;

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

public enum TrialPhaseEnum {

  PHASE_1("PHASE1"),
  PHASE_2("PHASE2"),
  PHASE_3("PHASE3"),
  PHASE_4("PHASE4");

  private final String value;

  TrialPhaseEnum(String value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return this.value;
  }
}
