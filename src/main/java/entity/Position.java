package entity;

public class Position {
	private int id_position;
	private int x;
	private int y;
	
	public Position () {
	}
	
	public Position(int id_position,int x, int y){
		this.id_position = id_position;
		this.x=x;
		this.y=y;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getId_position() {
		return id_position;
	}

	public void setId_position(int id_position) {
		this.id_position = id_position;
	}
	
}
