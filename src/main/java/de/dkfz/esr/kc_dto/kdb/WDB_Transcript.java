package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.json_library.GsonClass;
import java.io.Serializable;
import java.util.Objects;

public class WDB_Transcript extends GsonClass implements Serializable {

	private Integer tsl;
	private Integer bplength;
	private String ensemble_id;
	private Integer transcript_version;
	private String knowledgebase;

	private String biotype;

	public WDB_Transcript(Integer tsl, Integer bplength, String ensemble_id,
			Integer transcript_version,
			String knowledgebase, String biotype) {
		this.tsl = tsl;
		this.bplength = bplength;
		this.ensemble_id = ensemble_id;
		this.transcript_version = transcript_version;
		this.knowledgebase = knowledgebase;
		this.biotype = biotype;
	}

	public WDB_Transcript() {
	}

	public WDB_Transcript(Integer tsl, Integer bplength, String ensemble_id,
			String knowledgebase) {
		this.tsl = tsl;
		this.bplength = bplength;
		this.ensemble_id = ensemble_id;
		this.knowledgebase = knowledgebase;
	}

	public Integer getTranscript_version() {
		return transcript_version;
	}

	public void setTranscript_version(Integer transcript_version) {
		this.transcript_version = transcript_version;
	}

	public String getBiotype() {
		return biotype;
	}

	public void setBiotype(String biotype) {
		this.biotype = biotype;
	}

	public String getKnowledgebase() {
		return knowledgebase;
	}

	public void setKnowledgebase(String knowledgebase) {
		this.knowledgebase = knowledgebase;
	}

	public Integer getTsl() {
		return tsl;
	}

	public void setTsl(Integer tsl) {
		this.tsl = tsl;
	}

	public Integer getBplength() {
		return bplength;
	}

	public void setBplength(Integer bplength) {
		this.bplength = bplength;
	}

	public String getEnsemble_id() {
		return ensemble_id;
	}

	public void setEnsemble_id(String ensemble_id) {
		this.ensemble_id = ensemble_id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(tsl, bplength, ensemble_id, knowledgebase);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass() == o.getClass()) {
			WDB_Transcript s = (WDB_Transcript) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}
}
