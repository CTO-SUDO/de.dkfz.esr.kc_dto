package de.dkfz.esr.kc_dto.user_management;



import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class KC_User extends GsonClass {

	private String username;
	private String fullname;
	private String email;
	private List<KC_Group> groups;

	public KC_User() {
	}

	public KC_User(String username, String fullname, String email, List<KC_Group> groups) {
		this.username = username;
		this.fullname = fullname;
		this.email = email;
		this.groups = groups;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<KC_Group> getGroups() {
		return groups;
	}

	public void setGroups(List<KC_Group> groups) {
		this.groups = groups;
	}
}
