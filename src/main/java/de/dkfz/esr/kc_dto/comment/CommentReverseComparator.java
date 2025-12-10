package de.dkfz.esr.kc_dto.comment;



import java.util.Comparator;

public class CommentReverseComparator implements Comparator<Comment> {

	@Override
	public int compare(Comment o1, Comment o2) {
		if (o1.getDate().isBefore(o2.getDate())) {
			return -1;
		} else {
			return 1;
		}
	}
}
