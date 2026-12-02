package tema04;

public class Punto {
	// Atributos. Definen el estado
	private Integer x;
	private Integer y;
	// Métodos constructores
	public Punto() {
		this.x = 0;
		this.y = 0;
	}
	public Punto (Integer x, Integer y) {
		this.x = x;
		this.y = y;
	}
	//Getters y Setters
	/**
	 * @return the x
	 */
	public Integer getX() {
		return this.x;
	}
	/**
	 * @param x the x to set
	 */
	public void setX(Integer x) {
		this.x = x;
	}
	/**
	 * @return the y
	 */
	public Integer getY() {
		return this.y;
	}
	/**
	 * @param y the y to set
	 */
	public void setY(Integer y) {
		this.y = y;
	}
	// Métodos. Definen el comportamiento
	public void subir(Integer incremento) {
		this.y = this.y + incremento;
	}
	public Punto suma(Punto p) {
		return new Punto(this.x + p.x, this.y + p.y);
	}
	// Métodos de Object
	public boolean equals (Punto p) {
		boolean igualX = this.x.equals(p.x);
		boolean igualY = this.y.equals(p.y);
		return igualX && igualY;
	}
	public String toString () {
		return "x = " + this.x + ", y = " + this.y;
	}
	public void desplazar (Integer incremento) {
		this.x = this.x + incremento;
	}
	public void invertir () {
		
	}
}