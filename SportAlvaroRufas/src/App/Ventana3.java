package App;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class Ventana3 extends JPanel {

    String[] dias;
    int[] reservas;

    public Ventana3() {
    	dias = new String [] {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};
    	reservas = new int [] {0, 0, 0, 0, 0, 0, 0};
    }

    public void setReservas(int[] nuevasReservas) {
            this.reservas = nuevasReservas;
            repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("Reservas por día", 250, 40);

        int posEje = 280;
        int anchoBarra = 50;
        int espacioEntreBarras = 85;
        int pixelesPorReserva = 10;

        g2.drawLine(40, posEje, 620, posEje);

        for (int i = 0; i < reservas.length; i++) {
            int posXBarra = 55 + i * espacioEntreBarras;
            int alturaBarra = reservas[i] * pixelesPorReserva;
            int posYBarra = posEje - alturaBarra;

            g2.setColor(new Color(70, 130, 220));
            g2.fillRect(posXBarra, posYBarra, anchoBarra, alturaBarra);

            g2.setColor(Color.BLUE);
            g2.drawString(String.valueOf(reservas[i]), posXBarra + 18, posYBarra - 10);
            g2.drawString(dias[i], posXBarra + 10, posEje + 25);
        }
    }
    
    private void actualizarGrafico() {
    	
    }
    
}