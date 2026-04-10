package labPractice;

import java.time.LocalDate;
import java.util.List;

public class Songs implements Comparable<Songs>{
	private int sno;
	private String title;
	private List<String> artist;
	private LocalDate ryear;
	private int rating;
	public Songs(int sno, String title, List<String> artist, LocalDate ryear,int rating) {
		super();
		this.sno = sno;
		this.title = title;
		this.artist = artist;
		this.ryear = ryear;
		this.rating=rating;
		
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public List<String> getArtist() {
		return artist;
	}
	public void setArtist(List<String> artist) {
		this.artist = artist;
	}
	public LocalDate getRyear() {
		return ryear;
	}
	public void setRyear(LocalDate ryear) {
		this.ryear = ryear;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Songs [sno=" + sno + ", title=" + title + ", artist=" + artist + ", ryear=" + ryear + "rating:"+rating+ "]";
	}
	@Override
	public int compareTo(Songs s) {
		return Integer.compare(this.sno, s.getSno());
				}
	
}
