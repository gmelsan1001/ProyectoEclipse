package tema04;

public class Rectangulo {
	// Atributos. Definen el estado
	private Punto pInicial;
	private Integer ancho;
	private Integer alto;
	// Métodos constructores
	/**
	 * 
	 * @param pInicial
	 * @param ancho
	 * @param alto
	 */
	public Rectangulo(Punto pInicial, Integer ancho, Integer alto) {
		super();
		this.pInicial = pInicial;
		this.ancho = ancho;
		this.alto = alto;
	}
	//Getters y Setters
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
}
