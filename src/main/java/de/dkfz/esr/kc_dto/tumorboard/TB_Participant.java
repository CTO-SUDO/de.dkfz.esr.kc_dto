package de.dkfz.esr.kc_dto.tumorboard;



import de.dkfz.esr.json_library.GsonClass;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public class TB_Participant extends GsonClass implements Cloneable, Comparable<TB_Participant> {

	private String title;
	private String firstname;
	private String lastName;
	private String site;
	private String profession;
	private String institute;
	private Boolean guest;
	private Boolean active;

	private transient boolean new_entry;

	public TB_Participant(UUID participant_id, String title, String firstname, String lastName,
			String site, String profession, String institute, Boolean guest, Boolean active,
			List<Tumorboard> tumorboards) {
		this.participant_id = participant_id;
		this.title = title;
		this.firstname = firstname;
		this.lastName = lastName;
		this.site = site;
		this.profession = profession;
		this.institute = institute;
		this.guest = guest;
		this.active = active;
		this.tumorboards = tumorboards;
		setNew_entry(false);
	}

	public TB_Participant(UUID participant_id, String title, String firstname, String lastName,
			String site, String profession, String institute, Boolean guest, Boolean active) {
		this.participant_id = participant_id;
		this.title = title;
		this.firstname = firstname;
		this.lastName = lastName;
		this.site = site;
		this.profession = profession;
		this.institute = institute;
		this.guest = guest;
		this.active = active;
		setNew_entry(false);
	}

	public TB_Participant(String title, String firstname, String lastName, String site,
			String profession, String institute, Boolean guest, Boolean active) {
		this.participant_id = UUID.nameUUIDFromBytes(
				(TB_Participant.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.title = title;
		this.firstname = firstname;
		this.lastName = lastName;
		this.site = site;
		this.profession = profession;
		this.institute = institute;
		this.guest = guest;
		this.active = active;
		setNew_entry(false);
	}

	public TB_Participant(String firstname, String lastName, Boolean guest, Boolean active) {
		this.firstname = firstname;
		this.lastName = lastName;
		this.guest = guest;
		this.active = active;
		setNew_entry(false);
	}

	private UUID participant_id;

	private List<Tumorboard> tumorboards;

	public boolean isNew_entry() {
		return new_entry;
	}

	public void setNew_entry(boolean new_entry) {
		this.new_entry = new_entry;
	}

	public void setTumorboards(List<Tumorboard> tumorboards) {
		this.tumorboards = tumorboards;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public List<Tumorboard> getTumorboards() {
		if (tumorboards != null) {
			tumorboards.sort(null);
		}
		return tumorboards;
	}

	public TB_Participant() {
	}

	public String buildParticipantLabel() {
		String participantString = "";
		if (title != null && !title.equals("")) {
			participantString = participantString + title + " ";
		}
		participantString = participantString + firstname + " " + lastName;
		if (site != null && !site.equals("")) {
			participantString = participantString + ", " + site;
		}
		return participantString;
	}

	public String buildGuestLabel() {
		String guestString = "";
		if (title != null && !title.equals("")) {
			guestString = guestString + title + " ";
		}
		guestString = guestString + firstname + " " + lastName;
		if (profession != null && !profession.equals("")) {
			guestString = guestString + ", " + profession;
		}
		if (site != null && !site.equals("")) {
			guestString = guestString + ", " + site;
		}
		if (institute != null && !institute.equals("")) {
			guestString = guestString + ", " + institute;
		}
		return guestString;
	}

	public UUID getParticipant_id() {
		return participant_id;
	}

	public void setParticipant_id(UUID participant_id) {
		this.participant_id = participant_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public String getInstitute() {
		return institute;
	}

	public void setInstitute(String institute) {
		this.institute = institute;
	}

	public Boolean getGuest() {
		return guest != null ? guest : false;
	}

	public void setGuest(Boolean guest) {
		this.guest = guest;
	}

	@Override
	public int compareTo(TB_Participant other) {
		return this.lastName.compareTo(other.lastName);
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(participant_id, title, firstname, lastName, site, profession, institute, guest);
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
			TB_Participant s = (TB_Participant) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public TB_Participant clone() throws CloneNotSupportedException {
		return (TB_Participant) super.clone();
	}

}
