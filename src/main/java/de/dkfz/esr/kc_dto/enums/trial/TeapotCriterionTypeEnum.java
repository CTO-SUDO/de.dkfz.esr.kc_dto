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

public enum TeapotCriterionTypeEnum {

  DIAGNOSIS("teapot/diagnosis"),
  GENE("teapot/gene"),
  SCORE("teapot/score");

  private final String value;

  TeapotCriterionTypeEnum(String value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return this.value;
  }
}
