package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.kc_dto.kc_pool.EvidenceLevel;
import java.util.List;

public interface IWDB_InformationWithReference extends IWDB_Information {

	EvidenceLevel getHighestEvidenceLevelFromReferences();

	String getReferencesString();

	List<WDB_Reference> getReferences();

	void setReferences(List<WDB_Reference> references);
}
