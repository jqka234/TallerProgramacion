import javax.swing.*;

public class Main {

    public static void main(String[] args) {
       
        Mapa mapa = new Mapa(10);//crea un mapa de 10x10 casillas
        Explorador explorador = new Explorador(mapa);//ccrea al eplorador en el mapa
        Tesoro tesoro = new Tesoro(mapa);//crea el tesoro en el mapa

        JFrame ventana = new JFrame("Explorador del Tesoro");//crea la ventana principal
        PanelGrafico panel = new PanelGrafico(mapa, explorador, tesoro);

        ventana.add(panel); // Agrega el panel gráfico dentro de la ventana
        ventana.pack();     // Ajusta automáticamente el tamaño de la ventana
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cierra completamente el programa al cerrar la ventana
        ventana.setVisible(true); // Hace la ventana visible en pantalla


        while (!explorador.encontroTesoro(tesoro)) {//esta parte crea un buckle que acaba una vez el explorador encuentra el tesoro
            explorador.mover(tesoro);

            panel.repaint();

            try { Thread.sleep(300); } 
            catch (InterruptedException e) {}
        }

        JOptionPane.showMessageDialog(null, 
            "¡Tesoro encontrado!\nTotal de pasos: " + explorador.getPasos(),
            "Resultado", JOptionPane.INFORMATION_MESSAGE
        );//muestra un mensaje indicando que el tesoro ha sido encontrado y el numero de pasos dados por el explorador
    }
}
