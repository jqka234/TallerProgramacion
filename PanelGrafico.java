import javax.swing.*;
import java.awt.*;

public class PanelGrafico extends JPanel {

    private Mapa mapa;
    private Explorador explorador;
    private Tesoro tesoro;

    public PanelGrafico(Mapa mapa, Explorador explorador, Tesoro tesoro) {//metodo constructor que recibe el mapa, el explorador y el tesoro
        this.mapa = mapa;
        this.explorador = explorador;
        this.tesoro = tesoro;
        setPreferredSize(new Dimension(300, 300));//establece el tamaño del panel grafico a 300x300 pixeles
    }

    @Override
    public void paintComponent(Graphics g) {//metodod que dibuja el panel entero
        super.paintComponent(g);

        int size = getWidth() / mapa.getTamaño();//calcula el tamaño de cada casilla del mapa en relación al tamaño del mapa

        for (int i = 0; i < mapa.getTamaño(); i++) {//dibuja las casillas del mapa como una cuadrícula
            for (int j = 0; j < mapa.getTamaño(); j++) {
                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(i * size, j * size, size, size);
            }
        }

        g.setColor(Color.BLUE);
        g.fillOval(explorador.getX() * size, explorador.getY() * size, size, size);//aqui se dibuja al explorador, que es un circulo azul

        g.setColor(Color.YELLOW);
        g.fillOval(tesoro.getX() * size, tesoro.getY() * size, size, size);//aqui se dibuja el tesoro, que es un circulo amarillo
    }
}
