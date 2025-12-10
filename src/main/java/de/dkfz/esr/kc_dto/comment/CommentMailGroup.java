package de.dkfz.esr.kc_dto.comment;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.utility.UUIDv5Generator;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public class CommentMailGroup extends GsonClass {

	private UUID id;
	private String color_code;

	public CommentMailGroup(UUID id, String name, String email, String color_code) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.color_code = color_code;
	}

	private String name;
	private String email;
	private transient boolean new_entry;

	public CommentMailGroup(String name, String email, String color_code) {
		this.id = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				name + LocalDateTime.now() + new Random().nextFloat());
		this.name = name;
		this.email = email;
		this.color_code = color_code;
		setNew_entry(false);
	}

	public boolean isNew_entry() {
		return new_entry;
	}

	public void setNew_entry(boolean new_entry) {
		this.new_entry = new_entry;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getColor_code() {
		return color_code;
	}

	public void setColor_code(String color_code) {
		this.color_code = color_code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public CommentMailGroup() {
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public int hashCode() {
		return Objects.hash(getId(), getName(), getEmail());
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
			CommentMailGroup s = (CommentMailGroup) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}
}
