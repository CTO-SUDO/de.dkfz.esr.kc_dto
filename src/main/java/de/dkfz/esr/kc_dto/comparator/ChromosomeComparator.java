package de.dkfz.esr.kc_dto.comparator;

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

import java.util.Comparator;

public class ChromosomeComparator implements Comparator<String> {

	public int compare(String chrom1, String chrom2) {
		try {
			int i = Integer.parseInt(chrom1);
			if (i < 10) {
				chrom1 = "0" + i;
			}
		} catch (NumberFormatException ignore) {

		}
		try {
			int i = Integer.parseInt(chrom2);
			if (i < 10) {
				chrom2 = "0" + i;
			}
		} catch (NumberFormatException ignore) {

		}
		return chrom1.compareTo(chrom2);
	}
}
