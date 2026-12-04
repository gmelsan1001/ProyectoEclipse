package tema04;

public class Rectangulo {
	// Atributos
	private Punto pInicial;
	private Integer alto;
	private Integer ancho;

	// Constructores
	/**
	 * @param pInicial
	 * @param alto
	 * @param ancho
	 */
	public Rectangulo(Punto pInicial, Integer alto, Integer ancho) {
		this.pInicial = pInicial;
		this.alto = alto;
		this.ancho = ancho;
	}

	// Getters y setters
	/**
	 * @return the pInicial
	 */
	public Punto getpInicial() {
		return pInicial;
	}

	/**
	 * @param pInicial the pInicial to set
	 */
	public void setpInicial(Punto pInicial) {
		this.pInicial = pInicial;
	}

	/**
	 * @return the alto
	 */
	public Integer getAlto() {
		return alto;
	}

	/**
	 * @param alto the alto to set
	 */
	public void setAlto(Integer alto) {
		this.alto = alto;
	}

	/**
	 * @return the ancho
	 */
	
	public Integer getAncho() {
		return ancho;
	}

	/**
	 * @param ancho the ancho to set
	 */
	public void setAncho(Integer ancho) {
		this.ancho = ancho;
	}

	// Métodos de objeto

	public Punto getVerticeSuperiorDerecho() {
		Punto p = new Punto(pInicial.getX() + this.ancho, pInicial.getY() + this.alto);
		return p;
	}

	/**
	 * Calcula el área de un objeto rectángulo
	 * @return area
	 */
	public int getArea() {
		int area = this.alto * this.ancho;
		return area;
	}

	// Métodos heredados equals toString
	public boolean equals(Rectangulo r) {
		boolean equal = this.pInicial.equals(r.pInicial) && this.ancho.equals(r.ancho) && this.alto.equals(r.alto); //this.getArea() == r.getArea();
		return equal;
	}
	
	public String toString() {
		String s = "Punto inicial: " + pInicial.toString()
		+ "\nancho: " + this.ancho + "\nalto: " + this.alto;
		return s;
	}
}