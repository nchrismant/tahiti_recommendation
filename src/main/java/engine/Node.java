package engine;

public class Node {
	private int idNode; //meme id que les ids dans la BD
	private float g;
	private float f;
	private String nodeType;
	
	public Node(int idNode, float g, float f) {
		this.idNode = idNode;
		this.g = g;
		this.f = f;
	}
	
	public Node(int idNode) {
		this.idNode = idNode;
	}


	public int getIdNode() {
		return idNode;
	}

	public float getG() {
		return g;
	}

	public float getF() {
		return f;
	}

	public void setIdNode(int idNode) {
		this.idNode = idNode;
	}

	public void setG(float g) {
		this.g = g;
	}

	public void setF(float f) {
		this.f = f;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	
	
}
