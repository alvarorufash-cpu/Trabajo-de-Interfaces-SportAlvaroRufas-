package App;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class SportAlvaroRufas extends JFrame{
	
	JMenuBar barra;
	JMenu menu;
	JMenuItem itemVentana1;
	JMenuItem itemVentana2;
	JMenuItem itemVentana3;
	JMenuItem itemVentana4;
	
	JTabbedPane tabbedPane;
	
	Ventana1 panelVentana1;
	Ventana2 panelVentana2;
	Ventana3 panelVentana3;
	Ventana4 panelVentana4;
	
	
	public SportAlvaroRufas() {
		setTitle("SportAlvaroRufas");
		setSize(700, 500);
		setLocationRelativeTo(null);	
		setDefaultCloseOperation(EXIT_ON_CLOSE);	
		
		
		//TABBED PANE
		tabbedPane = new JTabbedPane();
		
		panelVentana1 = new Ventana1();
		panelVentana2 = new Ventana2();
		panelVentana3 = new Ventana3();
		panelVentana4 = new Ventana4();
		
		
		//MENU
		barra = new JMenuBar();
		menu = new JMenu("Ventanas");
		
		itemVentana1 = new JMenuItem("Ventana 1");
		itemVentana2 = new JMenuItem("Ventana 2");
		itemVentana3 = new JMenuItem("Ventana 3");
		itemVentana4 = new JMenuItem("Ventana 4");
		
		
		menu.add(itemVentana1);
		menu.add(itemVentana2);
		menu.add(itemVentana3);
		menu.add(itemVentana4);
		
		//Cada vez que se selecciona el item de un menu lleva a un JPanel del tabbedPane
		itemVentana1.addActionListener(e -> tabbedPane.setSelectedIndex(0));
		itemVentana2.addActionListener(e -> tabbedPane.setSelectedIndex(1));
		itemVentana3.addActionListener(e -> tabbedPane.setSelectedIndex(2));
		itemVentana4.addActionListener(e -> tabbedPane.setSelectedIndex(3));
		
		barra.add(menu);
		
		tabbedPane.addTab("Gestión de socios", panelVentana1);
		tabbedPane.addTab("Actividades y reservas", panelVentana2);
		tabbedPane.addTab("Gráficas", panelVentana3);
		tabbedPane.addTab("Ocupación", panelVentana4);
		
		
		//Añadir elementos
		setJMenuBar(barra);
		add(tabbedPane);
		
		
		//Se detecta cuando se cambia de pestaña en tabbed
		tabbedPane.addChangeListener(new ChangeListener() {		
			
			@Override
			public void stateChanged(ChangeEvent e) {
				if(tabbedPane.getSelectedIndex() == 1) {	//Si la pestaña que seleccionamos esta en la posicion 1 (Osea se la ventana 2)
					panelVentana2.cargarSocios(panelVentana1.ObtenerSocios());	//Los socios de la ventana 1 seran cargados en la ventana 2
				}
				
			}
		});
		
	}
	
	
	public static void main(String[] args) {
		new SportAlvaroRufas().setVisible(true);
	}

}
