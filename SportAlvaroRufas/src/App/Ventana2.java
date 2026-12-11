package App;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class Ventana2 extends JPanel {
	
	Ventana3 ventana3;
	
    JLabel lblSocio;
    JLabel lblActividad;
    JLabel lblDia;
    JLabel lblPlazas;
    JLabel lblReservas;
    
    JComboBox<String> comboSocio;
    JComboBox<String> comboActividad;
    JComboBox<String> comboDia;
    JTextField txtPlazas;

    JButton btnReservar;
    JButton btnEliminar;

    GridBagConstraints c;
    
    JTable tablaReservas;
    DefaultTableModel modeloReservas;

    public Ventana2() {
        c = new GridBagConstraints();
        setLayout(new GridBagLayout());
        c.insets = new Insets(10, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;

        // SOCIO
        lblSocio = new JLabel("Socio:");
        comboSocio = new JComboBox<>();

        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 0;
        add(lblSocio, c);

        c.gridx = 1;
        c.gridy = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        add(comboSocio, c);

        // ACTIVIDAD
        lblActividad = new JLabel("Actividad:");
        comboActividad = new JComboBox<>(new String[]{"Yoga", "Spinning", "Pilates", "CrossFit"});

        c.gridx = 2;
        c.gridy = 0;
        c.weightx = 0;
        add(lblActividad, c);

        c.gridx = 3;
        c.gridy = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        add(comboActividad, c);

        // DIA DE LA SEMANA
        lblDia = new JLabel("Día:");
        comboDia = new JComboBox<>(new String[]{
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
        });

        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0;
        add(lblDia, c);

        c.gridx = 1;
        c.gridy = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        add(comboDia, c);

        // PLAZAS
        lblPlazas = new JLabel("Plazas:");
        txtPlazas = new JTextField(10);

        c.gridx = 2;
        c.gridy = 1;
        c.weightx = 0;
        add(lblPlazas, c);

        c.gridx = 3;
        c.gridy = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        add(txtPlazas, c);

        // BOTONES
        btnReservar = new JButton("Reservar");
        btnEliminar = new JButton("Eliminar");

        c.gridy = 2;
        c.weightx = 0;

        c.gridx = 1;
        add(btnReservar, c);

        c.gridx = 2;
        add(btnEliminar, c);
        
        //TABLA
        
        lblReservas = new JLabel("Reservas");
        c.gridy = 4;
        c.gridx = 0;
        c.weightx = 0;
        c.insets = new Insets(20, 5, 0, 0);
        add(lblReservas, c);
        
        
        String[] columnas = {"Nombre de la reserva", "Actividad", "Día", "Plazas"};
        modeloReservas = new DefaultTableModel(columnas, 0) {
        	@Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaReservas = new JTable(modeloReservas);
        tablaReservas.setRowHeight(25);
        tablaReservas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaReservas.getTableHeader().setReorderingAllowed(false);
        
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 4;
        c.weightx = 1;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        c.insets = new Insets(5, 50, 20, 50);
        add(new JScrollPane(tablaReservas), c);
        
        
        //BOTON DE RESERVAR
        btnReservar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				nuevaReserva();
			}
		});
        
        //BOTON DE ELIMINAR
        btnEliminar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarReserva();
				
			}
		});
    }
    
    public void setVentana3(Ventana3 ventana3) {
        this.ventana3 = ventana3;
    }
    
    //CARGAMOS LOS SOCIOS DE LA VENTANA 1 EN LA VENTANA 2
    public void cargarSocios(ArrayList<String> socios) {
        comboSocio.removeAllItems();
        for (int i = 0; i < socios.size(); i++) {
            comboSocio.addItem(socios.get(i));
        }
    }
    
    
    private void nuevaReserva() {
    	
    	if(!validarFormulario()) {
    		return;
    	}
    	
        String Socio = (String) comboSocio.getSelectedItem();
        String Actividad = (String) comboActividad.getSelectedItem();
        String Dia = (String) comboDia.getSelectedItem();
        int Plazas = Integer.parseInt(txtPlazas.getText().trim());

        modeloReservas.addRow(new Object[]{Socio, Actividad, Dia, Plazas});
        
        limpiarFormulario();
    }
    
    
    private void eliminarReserva() {

        int fila = tablaReservas.getSelectedRow();
        if (fila == -1) {
            mostrarAviso("Selecciona la reserva que desea eliminar.");
            return;
        }

        String Socio = modeloReservas.getValueAt(fila, 0).toString();
        String Actividad = modeloReservas.getValueAt(fila, 1).toString();

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Quieres eliminar la reserva de " + Socio + " de la actividad " + Actividad + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            modeloReservas.removeRow(fila);
            limpiarFormulario();
        }
    }

	private void limpiarFormulario() {
    	tablaReservas.clearSelection();

        comboSocio.setSelectedIndex(0);
        comboActividad.setSelectedIndex(0);
        comboDia.setSelectedIndex(0);
        txtPlazas.setText("");
    }
	
	
	private void mostrarAviso(String mensaje) {
		JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Revisa los datos",
                JOptionPane.WARNING_MESSAGE);
		
	}
	
	 private boolean validarFormulario() {
		 
		 if (comboSocio.getSelectedItem() == null) {
	            mostrarAviso("Eliga un Socio");
	            comboSocio.requestFocusInWindow();
	            return false;
	        }

		 
		 if (txtPlazas.getText().isEmpty()) {
	            mostrarAviso("Escribe el numero de plazas para la reserva");
	            txtPlazas.requestFocusInWindow();
	            return false;
	        }
	        
	        return true;
	    }
}
