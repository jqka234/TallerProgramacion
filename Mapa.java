public class Mapa {
    protected int tamaño;

    public Mapa(int tamaño) {
        this.tamaño = tamaño;//el atributo tamaño guara cuantas casillas tendra el mapaa
    }

    public boolean dentroLimites(int x, int y) {
        return x >= 0 && x < tamaño && y >= 0 && y < tamaño;//aqui verifica si las coordenadas estan dentro de los limites del mapa, entre 0 y tamaaño
    }

    public int getTamaño() {
        return tamaño;//metodo getter
    }
}
