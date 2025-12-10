package de.dkfz.esr.kc_dto.comment;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class Comment extends GsonClass implements Comparable<Comment> {

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	protected LocalDateTime date;
	private String title;
	private String user;
	private String comment;
	private transient String reply;
	private List<Comment> answers;
	private List<String> keywords;
	private List<CommentMailGroup> commentMailGroups;

	public Comment(UUID comment_id, String title, String user, String comment,
			List<Comment> answers, List<String> keywords, List<CommentMailGroup> commentMailGroups,
			LocalDateTime date,
			List<CommentFile> files) {
		this.user = user;
		this.comment = comment;
		this.answers = answers;
		this.keywords = keywords;
		this.date = date;
		this.comment_id = comment_id;
		this.replycomment = false;
		this.replyoutput = true;
		this.files = files;
		this.title = title;
		this.edited = false;
		this.commentMailGroups = commentMailGroups;
	}

	public Comment(String user, UUID parent_comment_id, String title,
			String comment,
			List<Comment> answers,
			List<String> keywords, List<CommentMailGroup> commentMailGroups, LocalDateTime date,
			List<CommentFile> files) {
		this.user = user;
		this.comment = comment;
		this.answers = answers;
		this.keywords = keywords;
		this.commentMailGroups = commentMailGroups;
		this.date = date;
		this.files = files;
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.parent_comment_id = parent_comment_id;
		this.title = title;
		this.edited = false;
	}

	private UUID comment_id;
	private UUID parent_comment_id;
	private List<CommentFile> files;
	private transient Boolean replycomment;
	private transient Boolean replyoutput;

	private Boolean edited;

	public Comment(String title, String user, String comment,
			List<Comment> answers,
			List<String> keywords, List<CommentMailGroup> commentMailGroups, LocalDateTime date,
			List<CommentFile> files) {
		this.user = user;
		this.comment = comment;
		this.answers = answers;
		this.keywords = keywords;
		this.commentMailGroups = commentMailGroups;
		this.date = date;
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.title = title;
		this.files = files;
		this.edited = false;
	}

	public Comment() {
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.files = new ArrayList<>();
		this.commentMailGroups = new ArrayList<>();
		this.edited = false;
	}

	public Comment(UUID parent_comment_id) {
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.parent_comment_id = parent_comment_id;
		this.files = new ArrayList<>();
		this.commentMailGroups = new ArrayList<>();
		this.edited = false;
	}

	public Comment(UUID comment_id, String title, String user, String comment,
			List<Comment> answers, List<String> keywords, List<CommentMailGroup> commentMailGroups,
			LocalDateTime date,
			List<CommentFile> files, Boolean edited) {
		this.user = user;
		this.comment = comment;
		this.answers = answers;
		this.keywords = keywords;
		this.commentMailGroups = commentMailGroups;
		this.date = date;
		this.comment_id = comment_id;
		this.replycomment = false;
		this.replyoutput = true;
		this.files = files;
		this.title = title;
		this.edited = edited;
	}

	public Comment(String user, UUID parent_comment_id, String title,
			String comment,
			List<Comment> answers,
			List<String> keywords, List<CommentMailGroup> commentMailGroups, LocalDateTime date,
			List<CommentFile> files, Boolean edited) {
		this.user = user;
		this.comment = comment;
		this.answers = answers;
		this.keywords = keywords;
		this.commentMailGroups = commentMailGroups;
		this.date = date;
		this.files = files;
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.parent_comment_id = parent_comment_id;
		this.title = title;
		this.edited = edited;
	}

	public Comment(String title, String user, String comment,
			List<Comment> answers,
			List<String> keywords, List<CommentMailGroup> commentMailGroups, LocalDateTime date,
			List<CommentFile> files, Boolean edited) {
		this.user = user;
		this.comment = comment;
		this.answers = answers;
		this.keywords = keywords;
		this.commentMailGroups = commentMailGroups;
		this.date = date;
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.title = title;
		this.files = files;
		this.edited = edited;
	}

	public Comment(Boolean edited) {
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.files = new ArrayList<>();
		this.commentMailGroups = new ArrayList<>();
		this.edited = edited;
	}

	public Comment(UUID parent_comment_id, Boolean edited) {
		this.comment_id = UUID.nameUUIDFromBytes(
				(Comment.class.toString() + new Random().nextFloat() + System.nanoTime() +
						ZonedDateTime.of(LocalDateTime.now(), ZoneId.systemDefault()).toInstant()
								.toEpochMilli()).getBytes());
		this.replycomment = false;
		this.parent_comment_id = parent_comment_id;
		this.files = new ArrayList<>();
		this.commentMailGroups = new ArrayList<>();
		this.edited = edited;
	}

	public List<CommentMailGroup> getCommentMailGroups() {
		return commentMailGroups;
	}

	public void setCommentMailGroups(
			List<CommentMailGroup> commentMailGroups) {
		this.commentMailGroups = commentMailGroups;
	}

	public Boolean getEdited() {
		return edited;
	}

	public void setEdited(Boolean edited) {
		this.edited = edited;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Boolean getReplyoutput() {
		return replyoutput;
	}

	public void setReplyoutput(Boolean replyoutput) {
		this.replyoutput = replyoutput;
	}

	public String getReply() {
		return reply;
	}

	public void setReply(String reply) {
		this.reply = reply;
	}

	public UUID getParent_comment_id() {
		return parent_comment_id;
	}

	public void setParent_comment_id(UUID parent_comment_id) {
		this.parent_comment_id = parent_comment_id;
	}

	public Boolean getReplycomment() {
		return replycomment;
	}

	public void setReplycomment(Boolean replycomment) {
		this.replycomment = replycomment;
	}

	public UUID getComment_id() {
		return comment_id;
	}

	public void setComment_id(UUID comment_id) {
		this.comment_id = comment_id;
	}

	public List<String> getKeywords() {
		return keywords;
	}

	public void setKeywords(List<String> keywords) {
		this.keywords = keywords;
	}

	public List<Comment> getAnswers() {
		if (answers != null) {
			answers.sort(new CommentReverseComparator());
		}
		return answers;
	}

	public void setAnswers(List<Comment> answers) {
		this.answers = answers;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public List<CommentFile> getFiles() {
		return files;
	}

	public void setFiles(List<CommentFile> files) {
		this.files = files;
	}

	@Override
	public int compareTo(Comment other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.getDate().compareTo(other.getDate());
	}
}
