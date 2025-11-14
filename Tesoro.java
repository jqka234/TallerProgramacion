import java.util.Random;

public class Tesoro {
    protected int x;//coordenada en x que tiene el tesoro en el mapa
    protected int y;//coordenada en y que tiene el tesoro en el mapa

    public Tesoro(Mapa mapa) {
        Random r = new Random();
        this.x = r.nextInt(mapa.getTamaño());//genera una coordenada aleatoria en x dentro de los limites del mapa
        this.y = r.nextInt(mapa.getTamaño());//genera una coordenada aleatoria en y dentro de los limites del mapa
    }

    public int getX() { return x; }//metodo getter para la coordenada x del tesoro
    public int getY() { return y; }//metodo getter para la coordenada y del tesoro
}
