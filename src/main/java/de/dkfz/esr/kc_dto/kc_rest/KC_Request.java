package de.dkfz.esr.kc_dto.kc_rest;

import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;

/**
 * Knowledge Connector REST API request object.
 * <p>
 * This class represents a request to the Knowledge Connector REST API,
 * containing patient, user, genomic, gene, sample, and project information.
 * It implements Cloneable and Comparable interfaces for cloning and
 * comparison operations.
 *
 * @author CTO SUDO
 */
public class KC_Request extends GsonClass implements Cloneable, Comparable<KC_Request> {

	/**
	 * Patient identifier.
	 */
	private String pid;

	/**
	 * User identifier.
	 */
	private String user;

	/**
	 * Genomic identifier.
	 */
	private String genomic_id;

	/**
	 * Gene identifier.
	 */
	private String gene;

	/**
	 * Sample identifier.
	 */
	private String sample_id;

	/**
	 * Project identifier.
	 */
	private String project;

	/**
	 * Constructs a new KC_Request with the specified parameters.
	 *
	 * @param pid        the patient identifier
	 * @param user       the user identifier
	 * @param genomic_id the genomic identifier
	 * @param gene       the gene identifier
	 * @param sample_id  the sample identifier
	 * @param project    the project identifier
	 */
	public KC_Request(String pid, String user, String genomic_id, String gene,
			String sample_id, String project) {
		this.pid = pid;
		this.user = user;
		this.genomic_id = genomic_id;
		this.sample_id = sample_id;
		this.project = project;
		this.gene = gene;
	}

	/**
	 * Default constructor.
	 */
	public KC_Request() {
	}

	/**
	 * Gets the gene identifier.
	 *
	 * @return the gene identifier
	 */
	public String getGene() {
		return gene;
	}

	/**
	 * Sets the gene identifier.
	 *
	 * @param gene the gene identifier to set
	 */
	public void setGene(String gene) {
		this.gene = gene;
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
	 * Gets the user identifier.
	 *
	 * @return the user identifier
	 */
	public String getUser() {
		return user;
	}

	/**
	 * Sets the user identifier.
	 *
	 * @param user the user identifier to set
	 */
	public void setUser(String user) {
		this.user = user;
	}

	/**
	 * Gets the genomic identifier.
	 *
	 * @return the genomic identifier
	 */
	public String getGenomic_id() {
		return genomic_id;
	}

	/**
	 * Sets the genomic identifier.
	 *
	 * @param genomic_id the genomic identifier to set
	 */
	public void setGenomic_id(String genomic_id) {
		this.genomic_id = genomic_id;
	}

	/**
	 * Gets the sample identifier.
	 *
	 * @return the sample identifier
	 */
	public String getSample_id() {
		return sample_id;
	}

	/**
	 * Sets the sample identifier.
	 *
	 * @param sample_id the sample identifier to set
	 */
	public void setSample_id(String sample_id) {
		this.sample_id = sample_id;
	}

	/**
	 * Gets the project identifier.
	 *
	 * @return the project identifier
	 */
	public String getProject() {
		return project;
	}

	/**
	 * Sets the project identifier.
	 *
	 * @param project the project identifier to set
	 */
	public void setProject(String project) {
		this.project = project;
	}

	/**
	 * Compares this KC_Request with another based on patient identifier.
	 *
	 * @param other the other KC_Request to compare with
	 * @return a negative integer, zero, or a positive integer as this
	 *         patient identifier is less than, equal to, or greater
	 *         than the other
	 */
	@Override
	public int compareTo(KC_Request other) {
		return this.getPid().compareTo(other.getPid());
	}

	/**
	 * Returns a hash code value for this object.
	 *
	 * @return a hash code value for this object
	 */
	@Override
	public int hashCode() {
		return Objects.hash(pid, genomic_id, gene, sample_id, project);
	}

	/**
	 * Indicates whether some other object is equal to this one.
	 *
	 * @param o the reference object with which to compare
	 * @return true if this object is the same as the o argument; false otherwise
	 */
	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass() == o.getClass()) {
			KC_Request s = (KC_Request) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	/**
	 * Creates and returns a copy of this object.
	 *
	 * @return a clone of this instance
	 * @throws CloneNotSupportedException if cloning is not supported
	 */
	@Override
	public KC_Request clone() throws CloneNotSupportedException {
		KC_Request clone = (KC_Request) super.clone();
		clone.setProject(getProject() != null ? getProject() : null);
		return clone;
	}
}

