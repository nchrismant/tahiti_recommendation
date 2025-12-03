package entity;

public class Description {
	private float score;
	private String file;
	
	public Description(float score, String file) {
		this.score = score;
		this.file = file;
	}
	
	public float getScore() {
		return score;
	}
	public void setScore(float score) {
		this.score = score;
	}
	public String getFile() {
		return file;
	}
	public void setFile(String file) {
		this.file = file;
	}

	
}
