package test;

public class BookDetails implements Comparable<Object> {
	public final String bId, bName, bAuthor;
	public float bPrice;

	public BookDetails(String bId, String bName, String bAuthor, float bPrice) {
		this.bAuthor = bAuthor;
		this.bId = bId;
		this.bName = bName;
		this.bPrice = bPrice;
	}

	public String toString() {
		return bId + "\t" + bName + "\t" + bAuthor + "\t" + bPrice;
	}

	@Override
	public int compareTo(Object o) {
		BookDetails bd = (BookDetails) o;
		int c = bName.compareTo(bd.bName);
		if (c == 0) {
			return 0;
		} else if (c > 0) {
			return 1;
		} else {
			return -1;
		}
	}
}
