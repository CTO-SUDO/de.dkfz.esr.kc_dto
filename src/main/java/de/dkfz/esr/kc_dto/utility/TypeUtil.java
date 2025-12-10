package de.dkfz.esr.kc_dto.utility;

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

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Objects;

public class TypeUtil {

  public static Type getType(Type rawType, Type... typeArguments) {
    return TypeToken.getParameterized(rawType, typeArguments).getType();
  }

  public static Type getNestedType(Type... types) {
    if (Objects.isNull(types) || types.length == 0) {
      return null;
    }
    if (types.length == 1) {
      return types[0];
    }
    Type returnType = types[types.length - 1];
    for (int i = types.length - 2; i >= 0; i--) {
      returnType = getType(types[i], returnType);
    }
    return returnType;
  }
}
