package de.dkfz.esr.kc_dto.user_management;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.KCPermissionEnum;
import java.util.List;

public class KC_Group extends GsonClass {

	private String name;
	private List<String> projects;
	private List<KCPermissionEnum> permissions;

	public KC_Group(String name, List<String> projects, List<KCPermissionEnum> permissions) {
		this.name = name;
		this.projects = projects;
		this.permissions = permissions;
	}

	public KC_Group() {
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getProjects() {
		return projects;
	}

	public void setProjects(List<String> projects) {
		this.projects = projects;
	}

	public List<KCPermissionEnum> getPermissions() {
		return permissions;
	}

	public void setPermissions(List<KCPermissionEnum> permissions) {
		this.permissions = permissions;
	}
}
