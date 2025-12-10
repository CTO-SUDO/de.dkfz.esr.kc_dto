package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.Objects;

public class Presentation extends GsonClass implements Cloneable {

	private String pid;

	private Boolean finished;
	private String user;
	private String diagnosis;
	private String morphology;
	private String topology;
	private String analysis;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;
	private String additional_information;
	private String comment;
	private PresentationGenes genes;

	public Presentation(String pid, Boolean finished, String user, String diagnosis,
			String morphology, String topology, String analysis, LocalDateTime date,
			String additional_information, String comment,
			PresentationGenes genes) {
		this.pid = pid;
		this.finished = finished;
		this.user = user;
		this.diagnosis = diagnosis;
		this.morphology = morphology;
		this.topology = topology;
		this.analysis = analysis;
		this.date = date;
		this.additional_information = additional_information;
		this.comment = comment;
		this.genes = genes;
	}

	public Presentation() {
	}

	public String getPresentationStatus() {
		if (this.getFinished() == null) {
			this.setFinished(false);
			return "Ongoing";
		} else {
			return this.getFinished() ? "Finished" : "Ongoing";
		}
	}

	public String getAdditional_information() {
		return additional_information;
	}

	public void setAdditional_information(String additional_information) {
		this.additional_information = additional_information;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public PresentationGenes getGenes() {
		return genes;
	}

	public void setGenes(PresentationGenes genes) {
		this.genes = genes;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public Boolean getFinished() {
		return finished != null ? finished : false;
	}

	public void setFinished(Boolean finished) {
		this.finished = finished;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getMorphology() {
		return morphology;
	}

	public void setMorphology(String morphology) {
		this.morphology = morphology;
	}

	public String getTopology() {
		return topology;
	}

	public void setTopology(String topology) {
		this.topology = topology;
	}

	public String getAnalysis() {
		return analysis;
	}

	public void setAnalysis(String analysis) {
		this.analysis = analysis;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(pid, finished, user, diagnosis);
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
			Presentation s = (Presentation) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public Presentation clone() throws CloneNotSupportedException {
		return (Presentation) super.clone();
	}
}
