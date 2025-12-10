package de.dkfz.esr.kc_dto.comparator;



import de.dkfz.esr.kc_dto.biomarker.Biomarker;
import java.util.Comparator;

public class BiomarkerNameComparator implements Comparator<Biomarker> {

	public int compare(Biomarker biomarker1, Biomarker biomarker2) {
		if (biomarker1 == null || biomarker1.getBiomarker() == null || biomarker2 == null
				|| biomarker2.getBiomarker() == null
		) {
			return 0;
		}
		return biomarker1.getBiomarker().compareTo(biomarker2.getBiomarker());
	}
}
