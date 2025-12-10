package de.dkfz.esr.kc_dto.tumorboard;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateSerializer;
import de.dkfz.esr.kc_dto.enums.TumorboardStateEnum;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public class Tumorboard extends GsonClass implements Cloneable, Comparable<Tumorboard> {

	@JsonSerialize(using = LocalDateSerializer.class)
	@JsonDeserialize(using = LocalDateDeserializer.class)
	private LocalDate date;
	private TB_Patients patients;
	private TB_Participants participants;
	private TumorboardStateEnum state;
	private UUID tumorboard_id;

	public Tumorboard(UUID tumorboard_id, LocalDate date, TB_Patients patients,
			TB_Participants participants, TumorboardStateEnum state) {
		this.date = date;
		this.patients = patients;
		this.participants = participants;
		this.state = state;
		this.tumorboard_id = tumorboard_id;
	}

	public Tumorboard(LocalDate date, TB_Patients patients, TB_Participants participants,
			TumorboardStateEnum state) {
		this.tumorboard_id = UUID.nameUUIDFromBytes(
				(Tumorboard.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.date = date;
		this.patients = patients;
		this.participants = participants;
		this.state = state;
	}

	public Tumorboard(LocalDate date) {
		this.date = date;
		this.participants = new TB_Participants();
		this.patients = new TB_Patients();
		this.state = TumorboardStateEnum.Open;
		this.tumorboard_id = UUID.nameUUIDFromBytes(
				(Tumorboard.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
	}

	public Tumorboard() {
	}

	public String buildParticipantsLabel() {
		StringBuilder participantsString = new StringBuilder();
		if (participants != null && participants.getParticipants().size() > 0) {
			participantsString.append(participants.getParticipants().get(0).buildParticipantLabel());
			if (participants.getParticipants().size() > 1) {
				for (int i = 1; i < participants.getParticipants().size(); i++) {
					participantsString.append("; ")
							.append(participants.getParticipants().get(i).buildParticipantLabel());
				}
			}
		}
		return participantsString.toString();
	}

	public UUID getTumorboard_id() {
		return tumorboard_id;
	}

	public void setTumorboard_id(UUID tumorboard_id) {
		this.tumorboard_id = tumorboard_id;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public TB_Patients getPatients() {
		return patients != null ? patients : new TB_Patients();
	}

	public void setPatients(TB_Patients patients) {
		this.patients = patients;
	}

	public TB_Participants getParticipants() {
		return participants != null ? participants : new TB_Participants();
	}

	public void setParticipants(TB_Participants participants) {
		this.participants = participants;
	}

	public TumorboardStateEnum getState() {
		return state;
	}

	public void setState(TumorboardStateEnum state) {
		this.state = state;
	}

	public Integer getPatientAmount() {
		return patients != null ? patients.getPatients().size() : 0;
	}

	@Override
	public int compareTo(Tumorboard other) {
		return other.getDate().compareTo(this.getDate());
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(date, patients, participants, state);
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
			Tumorboard s = (Tumorboard) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public Tumorboard clone() throws CloneNotSupportedException {
		Tumorboard clone = (Tumorboard) super.clone();

		if (this.getPatients() != null) {
			clone.setPatients(getPatients().clone());
		} else {
			clone.setPatients(new TB_Patients());
		}

		if (this.getParticipants() != null) {
			clone.setParticipants(getParticipants().clone());
		} else {
			clone.setParticipants(new TB_Participants());
		}

		return clone;
	}

}
