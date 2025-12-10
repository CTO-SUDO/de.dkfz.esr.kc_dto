package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum KCPermissionEnum {

	MateoDBReadPending("Read Pending Data From Mateo-DB"),
	MateoDBReadApproved("Read Approved Data From Mateo-DB"),
	MateoDBReadDeleted("Read Deleted Data From Mateo-DB"),
	MateoDBReadExtern("Read External WDB Data From Mateo-DB"),
	MateoDBReadRejected("Read Rejected WDB Data From Mateo-DB"),

	MateoDBReadHistory("Read History for Entries From Mateo-DB"),

	MateoDBEditOwnApproved("Edit Own Approved Entries From Mateo-DB"),
	MateoDBEditOwnDeleted("Edit Own Deleted Entries From Mateo-DB"),
	MateoDBEditOwnPending("Edit Own Pending Entries From Mateo-DB"),
	MateoDBEditOwnRejected("Edit Own Rejected WDB Data From Mateo-DB"),

	MateoDBEditApproved("Edit Approved Entries From Mateo-DB"),
	MateoDBEditDeleted("Edit Deleted Entries From Mateo-DB"),
	MateoDBEditPending("Edit Pending Entries From Mateo-DB"),
	MateoDBEditExtern("Edit External WDB Data From Mateo-DB"),
	MateoDBEditRejected("Edit Rejected WDB Data From Mateo-DB"),

	MateoDBCreateEntries("Create Entries in Mateo-DB"),

	MateoDBReadCoreData("Read Core Data From Mateo-DB"),
	MateoDBReadMetaData("Read Meta Data From Mateo-DB"),

	MateoDBSetApproved("Change Status To Approved In Mate-DB"),
	MateoDBSetPending("Change Status To Pending In Mate-DB"),
	MateoDBSetRejected("Change Status To Rejected In Mate-DB"),
	MateoDBSetDeleted("Change Status To Deleted In Mate-DB"),

	MateoDBPermanentDelete("Delete Entry Permanent In Mateo-DB");

	private final String value;

	KCPermissionEnum(String value) {
		this.value = value;
	}

	public static KCPermissionEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return KCPermissionEnum
				.valueOf(KCPermissionEnum.class, name);
	}

	public static KCPermissionEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (KCPermissionEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (KCPermissionEnum v : values()) {
			list.add(v.toString());
		}
		return list;
	}

	@Override
	public String toString() {
		return this.value;
	}

	public String getName() {
		return this.name();
	}
}
