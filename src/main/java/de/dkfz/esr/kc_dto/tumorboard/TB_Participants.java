package de.dkfz.esr.kc_dto.tumorboard;



import de.dkfz.esr.json_library.GsonClass;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TB_Participants extends GsonClass implements Cloneable {

	private List<TB_Participant> participants;
	private List<TB_Participant> guests;

	public TB_Participants(List<TB_Participant> participants, List<TB_Participant> guests) {
		this.participants = participants;
		this.guests = guests;
	}

	public TB_Participants() {
		participants = new ArrayList<>();
		guests = new ArrayList<>();
	}

	public List<TB_Participant> getAll() {
		List<TB_Participant> all = new ArrayList<>();
		all.addAll(getGuests());
		all.addAll(getParticipants());
		return all;
	}

	public List<TB_Participant> getGuests() {
		return guests != null ? guests : new ArrayList<>();
	}

	public void setGuests(List<TB_Participant> guests) {
		this.guests = guests;
	}

	public List<TB_Participant> getParticipants() {
		return participants != null ? participants : new ArrayList<>();
	}

	public void setParticipants(
			List<TB_Participant> participants) {
		this.participants = participants;
	}

	public String buildParticipantsLabel() {
		StringBuilder participantsString = new StringBuilder();
		if (participants != null && participants.size() > 0) {
			participantsString.append(participants.get(0).buildParticipantLabel());
			if (participants.size() > 1) {
				for (int i = 1; i < participants.size(); i++) {
					participantsString.append("; ").append(participants.get(i).buildParticipantLabel());
				}
			}
		}
		return participantsString.toString();
	}

	public String buildGuestsLabel() {
		StringBuilder guestsString = new StringBuilder();
		if (guests != null && guests.size() > 0) {
			guestsString.append(guests.get(0).buildGuestLabel());
			if (guests.size() > 1) {
				for (int i = 1; i < guests.size(); i++) {
					guestsString.append("; ").append(guests.get(i).buildGuestLabel());
				}
			}
		}
		return guestsString.toString();
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(participants, guests);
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
			TB_Participants s = (TB_Participants) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public TB_Participants clone() throws CloneNotSupportedException {
		TB_Participants clone = (TB_Participants) super.clone();

		if (this.getParticipants() != null) {
			List<TB_Participant> participants = new ArrayList<>();
			for (TB_Participant participant : this.getParticipants()) {
				participants.add(participant.clone());
			}
			clone.setParticipants(participants);
		} else {
			clone.setParticipants(null);
		}

		if (this.getGuests() != null) {
			List<TB_Participant> guests = new ArrayList<>();
			for (TB_Participant guest : this.getGuests()) {
				guests.add(guest.clone());
			}
			clone.setGuests(guests);
		} else {
			clone.setGuests(null);
		}

		return clone;
	}

}
