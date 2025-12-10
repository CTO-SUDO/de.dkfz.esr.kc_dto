package de.dkfz.esr.kc_dto.comment;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Random;
import java.util.UUID;

public class CommentFile extends GsonClass {

	private UUID id;
	private UUID comment_id;
	private String name;
	private Long size;
	private String type;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	private byte[] file;

	public CommentFile() {
	}

	public CommentFile(UUID id, String name, Long size, String type, LocalDateTime date) {
		this.id = id;
		this.name = name;
		this.size = size;
		this.type = type;
		this.date = date;
	}

	public CommentFile(String name, Long size, String type, LocalDateTime date) {
		this.id = UUID.nameUUIDFromBytes(
				(CommentFile.class + name + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.name = name;
		this.size = size;
		this.type = type;
		this.date = date;
	}

	public CommentFile(UUID id, String name, Long size, String type, LocalDateTime date,
			UUID comment_id) {
		this.id = id;
		this.name = name;
		this.size = size;
		this.type = type;
		this.comment_id = comment_id;
		this.date = date;
	}

	public CommentFile(String name, Long size, String type, LocalDateTime date, UUID comment_id) {
		this.id = UUID.nameUUIDFromBytes(
				(CommentFile.class + name + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.name = name;
		this.size = size;
		this.type = type;
		this.comment_id = comment_id;
		this.date = date;
	}

	public UUID getComment_id() {
		return comment_id;
	}

	public void setComment_id(UUID comment_id) {
		this.comment_id = comment_id;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getSize() {
		return size;
	}

	public void setSize(Long size) {
		this.size = size;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public byte[] getFile() {
		return file;
	}

	public void setFile(byte[] file) {
		this.file = file;
	}
}
