package de.dkfz.esr.kc_dto.trial;

import de.dkfz.esr.json_library.GsonClass;

import java.util.Objects;

/**
 * Request object for clinical trial queries.
 * <p>
 * This class represents a request to retrieve clinical trial information
 * from a specific knowledge base using a registry identifier.
 *
 * @author CTO SUDO
 */
public class TrialRequest extends GsonClass {

    /**
     * Knowledge base identifier.
     */
    private String knowledgeBase;

    /**
     * Registry identifier for the trial.
     */
    private String registryId;

    /**
     * Default constructor.
     * <p>
     * Required for Jackson deserialization to work properly.
     */
    public TrialRequest() {
    }

    /**
     * Constructs a new TrialRequest with the specified knowledge base and registry ID.
     *
     * @param knowledgeBase the knowledge base identifier
     * @param registryId    the registry identifier for the trial
     */
    public TrialRequest(String knowledgeBase, String registryId) {
        this.knowledgeBase = knowledgeBase;
        this.registryId = registryId;
    }

    /**
     * Gets the knowledge base identifier.
     *
     * @return the knowledge base identifier
     */
    public String getKnowledgeBase() {
        return knowledgeBase;
    }

    /**
     * Gets the registry identifier.
     *
     * @return the registry identifier
     */
    public String getRegistryId() {
        return registryId;
    }

    /**
     * Returns a hash code value for this object.
     *
     * @return a hash code value for this object
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.knowledgeBase, this.registryId);
    }

    /**
     * Indicates whether some other object is equal to this one.
     *
     * @param obj the reference object with which to compare
     * @return true if this object is the same as the obj argument; false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrialRequest)) {
            return false;
        }
        TrialRequest trialRequest = (TrialRequest) obj;
        return trialRequest.hashCode() == this.hashCode();
    }
}
