import java.util.ArrayList;
import java.util.Random;

public class Explorador {
    protected int x;
    protected int y;
    protected int pasos;
    protected Mapa mapa;
    protected ArrayList<String> historial = new ArrayList<>();//crea una lista para guardar el historial de movimientos del explorador

    public Explorador(Mapa mapa) {//metodo constructor que recibe el mapa y ubica al exploraor en una posicion aleatoria
        this.mapa = mapa;
        Random r = new Random();
        this.x = r.nextInt(mapa.getTamaño());
        this.y = r.nextInt(mapa.getTamaño());
        pasos = 0;

        historial.add("Inicio: (" + x + ", " + y + ")");
    }

    protected int distancia(int nx, int ny, Tesoro t) {
        return Math.abs(nx - t.x) + Math.abs(ny - t.y);//cccalcula la distancia con la formula de distancia manhattan
    }

    public void mover(Tesoro t) {
        int mejorX = x;
        int mejorY = y;
        int mejorDist = Integer.MAX_VALUE;//evalua los cuatro movimientos posibles y selecciona la posición dentro del mapa que tenga la menor distancia al tesoro


        int[][] movimientos = {//recorre una lista con los posibles movimientos
            {x, y - 1},//arriba
            {x, y + 1},//abajo
            {x - 1, y},//izquierda
            {x + 1, y}//derechaa
        };

        for (int[] mov : movimientos) {//esta parte recorre cada movimiento posible verifica que esté dentro del mapa y se queda con el que deje al explorador más cerca del tesoro

            int nx = mov[0];
            int ny = mov[1];

            if (mapa.dentroLimites(nx, ny)) {
                int dist = distancia(nx, ny, t);
                if (dist < mejorDist) {
                    mejorDist = dist;
                    mejorX = nx;
                    mejorY = ny;
                }
            }
        }

        x = mejorX;
        y = mejorY;
        pasos++;
        historial.add("Paso " + pasos + ": (" + x + ", " + y + ")");//actualiza la posicion del explorador y agrega el movimiento al historial
    }

    public boolean encontroTesoro(Tesoro t) {//verifica si el explorador ha encontrado el tesoro
        return x == t.x && y == t.y;
    }

    public int getPasos() { return pasos; }//metodo getter para el numero de pasos dados por el explorador
    public int getX() { return x; }//metodo getter para la coordenada x del explorador
    public int getY() { return y; }//metodo getter para la coordenada y del explorador
}
