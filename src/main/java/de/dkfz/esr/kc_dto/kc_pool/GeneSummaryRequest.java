package de.dkfz.esr.kc_dto.kc_pool;

import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.GeneSummaryTypeEnum;

/**
 * Request object for gene summary queries.
 * <p>
 * This class represents a request to retrieve gene summary information
 * for a specific patient and gene summary type. It is used to query
 * different types of gene summaries such as genes with hits, full
 * genetic biomarkers, genes of interest, or actionable genes.
 *
 * @author CTO SUDO
 */
public class GeneSummaryRequest extends GsonClass {

	/**
	 * Patient identifier.
	 */
	private String pid;

	/**
	 * Type of gene summary to retrieve.
	 */
	private GeneSummaryTypeEnum type;

	/**
	 * Constructs a new GeneSummaryRequest with the specified patient ID and type.
	 *
	 * @param pid  the patient identifier
	 * @param type the type of gene summary to retrieve
	 */
	public GeneSummaryRequest(String pid, GeneSummaryTypeEnum type) {
		this.pid = pid;
		this.type = type;
	}

	/**
	 * Default constructor.
	 */
	public GeneSummaryRequest() {
	}

	/**
	 * Gets the patient identifier.
	 *
	 * @return the patient identifier
	 */
	public String getPid() {
		return pid;
	}

	/**
	 * Sets the patient identifier.
	 *
	 * @param pid the patient identifier to set
	 */
	public void setPid(String pid) {
		this.pid = pid;
	}

	/**
	 * Gets the gene summary type.
	 *
	 * @return the gene summary type
	 */
	public GeneSummaryTypeEnum getType() {
		return type;
	}

	/**
	 * Sets the gene summary type.
	 *
	 * @param type the gene summary type to set
	 */
	public void setType(GeneSummaryTypeEnum type) {
		this.type = type;
	}
}
