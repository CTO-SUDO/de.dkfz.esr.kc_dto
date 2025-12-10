package de.dkfz.esr.kc_dto.utility;



import de.dkfz.esr.kc_dto.enums.KCPermissionEnum;
import de.dkfz.esr.kc_dto.user_management.KC_Group;
import java.util.List;

public class PermissionHelper {

	private static PermissionHelper instance;

	/**
	 *
	 */
	private PermissionHelper() {
	}

	/**
	 * @return
	 */
	public static PermissionHelper get() {
		if (instance == null) {
			instance = new PermissionHelper();
		}
		return instance;
	}

	public boolean permissionGranted(KCPermissionEnum neededpermission, String neededProject,
			List<KC_Group> groups) {
		return groups.stream().anyMatch(
				a -> a.getPermissions().contains(neededpermission) && a.getProjects()
						.contains(neededProject));
	}
}
