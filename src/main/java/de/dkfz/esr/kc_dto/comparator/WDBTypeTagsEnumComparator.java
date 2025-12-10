package de.dkfz.esr.kc_dto.comparator;



import java.util.Comparator;

public class WDBTypeTagsEnumComparator implements Comparator<String> {

	public int compare(String ibd1, String ibd2) {
		return ibd1.replace("Other", "00_OTHER").replace("Select all DNA Alteration Types", "01_DNA")
				.compareTo(
						ibd2.replace("Select all DNA Alteration Types", "01_DNA").replace("Other", "00_OTHER"));
	}
}
