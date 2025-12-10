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

public enum TrialCriterionTypeEnum {

  DIAGNOSIS("diagnosis"),
  GENE("gene"),
  SCORE("score");

  private final String value;

  TrialCriterionTypeEnum(String value) {
    this.value = value;
  }

  public static TrialCriterionTypeEnum get(String s) {
    if (s.equals("teapot/diagnosis")) {
      return TrialCriterionTypeEnum.DIAGNOSIS;
    }
    if (s.equals("teapot/gene")) {
      return TrialCriterionTypeEnum.GENE;
    }
    if (s.equals("teapot/score")) {
      return TrialCriterionTypeEnum.SCORE;
    }
    return null;
  }

  @Override
  public String toString() {
    return this.value;
  }
}
