package de.dkfz.esr.kc_dto.comment;



import de.dkfz.esr.json_library.GsonClass;
import java.util.ArrayList;
import java.util.List;

public class Comments extends GsonClass {

	protected final String version = "1.0.0";

	private List<Comment> comments;
	private String pid;

	public Comments() {
		this.comments = new ArrayList<>();
	}

	public Comments(List<Comment> comments) {
		this.comments = comments;
	}

	public int getAmountComments() {
		int amount = comments.size();
		for (Comment comment : comments) {
			amount += comment.getAnswers() != null ? comment.getAnswers().size() : 0;
		}
		return amount;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getVersion() {
		return version;
	}

	public List<Comment> getComments() {
		if (comments != null) {
			comments.sort(new CommentComparator());
		}
		return comments;
	}

	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}
}

