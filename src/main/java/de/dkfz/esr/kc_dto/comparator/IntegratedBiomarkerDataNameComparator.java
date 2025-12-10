package de.dkfz.esr.kc_dto.comparator;



import de.dkfz.esr.kc_dto.kc_pool.IntegratedBiomarkerData;
import java.util.Comparator;

public class IntegratedBiomarkerDataNameComparator implements Comparator<IntegratedBiomarkerData> {

	public int compare(IntegratedBiomarkerData ibd1, IntegratedBiomarkerData ibd2) {
		if (ibd1 != null && ibd2 != null && ibd1.getName() != null && ibd2.getName() != null) {
			Integer v1;
			try {
				v1 = Integer.valueOf(ibd1.getName().split(" ")[0].substring(2));
			} catch (Exception e) {
				v1 = 0;
			}
			Integer v2;
			try {
				v2 = Integer.parseInt(ibd2.getName().split(" ")[0].substring(2));
			} catch (Exception e) {
				v2 = 0;
			}
			return v1.compareTo(v2);
		} else {
			return 0;
		}
	}
}
