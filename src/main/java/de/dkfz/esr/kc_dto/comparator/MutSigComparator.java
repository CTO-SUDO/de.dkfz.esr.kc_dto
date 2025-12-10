package de.dkfz.esr.kc_dto.comparator;



import de.dkfz.esr.kc_dto.kc_pool.MutSig;
import java.util.Comparator;

public class MutSigComparator implements Comparator<MutSig> {

	public int compare(MutSig mutsig1, MutSig mutsig2) {
		return Integer.compare(mutsig1.getSampleOrderNo(), mutsig2.getSampleOrderNo());
	}
}
