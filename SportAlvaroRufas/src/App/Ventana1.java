package App;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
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

public class Ventana1 extends JPanel {

    JLabel lblNombre;
    JLabel lblApellidos;
    JLabel lblTelefono;
    JLabel lblEdad;
    JLabel lblCuota;
    JLabel lblNumeroSocios;
    
    JTextField txtNombre;
    JTextField txtApellidos;
    JTextField txtTelefono;
    JTextField txtEdad;
    
    JComboBox<String> comboCuota;
    
    JButton btnAlta;
    JButton btnModificar;
    JButton btnEliminar;
    
    JTable tabla;
    DefaultTableModel modelo;
        
    GridBagConstraints c;
    
    ArrayList<String> socios;
    
    public Ventana1() {
        setLayout(new GridBagLayout());
        c = new GridBagConstraints();
        c.insets = new Insets(10, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;

        // CAMPO NOMBRE
        lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField(18);
        
        c.gridx = 0; 
        c.gridy = 0;
        c.fill = GridBagConstraints.NONE; 
        c.weightx = 0;
        add(lblNombre, c);
        
        c.gridx = 1; 
        c.gridy = 0;
        c.fill = GridBagConstraints.HORIZONTAL; 
        c.weightx = 1;
        add(txtNombre, c);
        
        //CAMPO APELLIDO
        
        lblApellidos = new JLabel("Apellidos:");
        txtApellidos = new JTextField(18);

        c.gridx = 2; 
        c.gridy = 0;
        c.fill = GridBagConstraints.NONE; 
        c.weightx = 0;
        add(lblApellidos, c);

        c.gridx = 3; 
        c.gridy = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        add(txtApellidos, c);

        // CAMPO TELEFONO
        lblTelefono = new JLabel("Teléfono:");
        txtTelefono = new JTextField(18);
        
        c.gridx = 0;
        c.gridy = 1;
        c.fill = GridBagConstraints.NONE; 
        c.weightx = 0;
        add(lblTelefono, c);

        c.gridx = 1;
        c.gridy = 1;
        c.fill = GridBagConstraints.HORIZONTAL; 
        c.weightx = 1;
        add(txtTelefono, c);
        
        // CAMPO EDAD
        
        lblEdad = new JLabel("Edad:");
        txtEdad = new JTextField(10);

        c.gridx = 2; 
        c.gridy = 1;
        c.fill = GridBagConstraints.NONE; 
        c.weightx = 0;
        add(lblEdad, c);

        c.gridx = 3; 
        c.gridy = 1;
        c.fill = GridBagConstraints.HORIZONTAL; 
        c.weightx = 1;
        add(txtEdad, c);

        // CUOTA
        lblCuota = new JLabel("Cuota:");
        comboCuota = new JComboBox<>(new String[]{"Básica", "Completa", "Estudiante"});

        c.gridx = 0; 
        c.gridy = 2;
        c.fill = GridBagConstraints.NONE; 
        c.weightx = 0;
        add(lblCuota, c);

        c.gridx = 1; 
        c.gridy = 2;
        c.fill = GridBagConstraints.HORIZONTAL; 
        c.weightx = 1;
        add(comboCuota, c);

        //BOTONES
        btnAlta = new JButton("Alta");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");

        c.gridy = 3;
        c.fill = GridBagConstraints.NONE; 
        c.weightx = 0;

        c.gridx = 1;
        add(btnAlta, c);
        
        c.gridx = 2;
        add(btnModificar, c);
        
        c.gridx = 3;
        add(btnEliminar, c);
        
        
        //Numero de Socios
        lblNumeroSocios = new JLabel();
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 4;
        c.weightx = 0;
        c.weighty = 0;
        c.fill = GridBagConstraints.NONE;
        add(lblNumeroSocios, c);

        // TABLA
        String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"};
        
        modelo = new DefaultTableModel(columnas, 0) {
        	@Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);
        
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 4;
        c.weightx = 1;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        add(new JScrollPane(tabla), c);
        
        
        //ACCION DE LOS BOTONES
        btnAlta.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                altaSocio();
            }
        });

        btnModificar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                modificarSocio();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarSocio();
            }
        });

        
        // Detectar cambios en la selección de filas.
        tabla.getSelectionModel().addListSelectionListener(
                new ListSelectionListener() {

            @Override
            public void valueChanged(ListSelectionEvent e) {
            	
                if (!e.getValueIsAdjusting()) {
                    cargarSocioSeleccionado();
                }
            }
        });

        actualizarNumeroSocios();
    }

    
    //Confirmar que no hay campos vacios
    private boolean validarFormulario(int filaIgnorada) {

        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String edadTexto = txtEdad.getText().trim();

        if (nombre.isEmpty()) {
            mostrarAviso("Escribe el nombre del socio.");
            txtNombre.requestFocusInWindow();
            return false;
        }

        if (apellidos.isEmpty()) {
            mostrarAviso("Escribe los apellidos del socio.");
            txtApellidos.requestFocusInWindow();
            return false;
        }

        if (telefono.isEmpty()) {
            mostrarAviso("Escribe el teléfono del socio.");
            txtTelefono.requestFocusInWindow();
            return false;
        }

        if (edadTexto.isEmpty()) {
            mostrarAviso("Escribe la edad del socio.");
            txtEdad.requestFocusInWindow();
            return false;
        }
        
        if (existeSocioDuplicado(nombre, telefono, filaIgnorada)) {
            mostrarAviso("Ya existe un socio con ese teléfono o nombre completo.");
            return false;
        }
        
        return true;
    }
    
    
    private boolean existeSocioDuplicado(String nombre, String telefono, int filaIgnorada) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (i == filaIgnorada) {
                continue;
            }

            String nombreFila = modelo.getValueAt(i, 0).toString();
            String telefonoFila = modelo.getValueAt(i, 2).toString();

            boolean mismoTelefono = telefono.equalsIgnoreCase(telefonoFila);
            boolean mismoNombre = nombre.equalsIgnoreCase(nombreFila);

            if (mismoTelefono || mismoNombre) {
                return true;
            }
        }

        return false;
    }
    

    //ALTA
    private void altaSocio() {

        if (!validarFormulario(-1)) {	//-1 xq es la posicion de la fila
            return;	//Vuelve al metodo anterior
        }

        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        int edad = Integer.parseInt(txtEdad.getText().trim());
        String cuota = (String) comboCuota.getSelectedItem();

        modelo.addRow(new Object[]{nombre, apellidos, telefono, edad, cuota});

        limpiarFormulario();
        actualizarNumeroSocios();
    }

    // MODIFICAR
    private void modificarSocio() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarAviso("Selecciona el socio que quieres modificar.");
            return;
        }

        if (!validarFormulario(fila)) {
            return;
        }

        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        int edad = Integer.parseInt(txtEdad.getText().trim());
        String cuota = (String) comboCuota.getSelectedItem();

        modelo.setValueAt(nombre, fila, 0);
        modelo.setValueAt(apellidos, fila, 1);
        modelo.setValueAt(telefono, fila, 2);
        modelo.setValueAt(edad, fila, 3);
        modelo.setValueAt(cuota, fila, 4);

        limpiarFormulario();
        actualizarNumeroSocios();
    }

  
    // ELIMINAR
    private void eliminarSocio() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarAviso("Selecciona el socio que quieres eliminar.");
            return;
        }

        String nombre = modelo.getValueAt(fila, 0).toString();
        String apellidos = modelo.getValueAt(fila, 1).toString();

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Quieres eliminar a " + nombre + " " + apellidos + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            modelo.removeRow(fila);
            limpiarFormulario();
            actualizarNumeroSocios();
        }
    }
    
  //CARGAR FILA
    private void cargarSocioSeleccionado() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }

        txtNombre.setText(modelo.getValueAt(fila, 0).toString());
        txtApellidos.setText(modelo.getValueAt(fila, 1).toString());
        txtTelefono.setText(modelo.getValueAt(fila, 2).toString());
        txtEdad.setText(modelo.getValueAt(fila, 3).toString());
        comboCuota.setSelectedItem(modelo.getValueAt(fila, 4).toString());
    }

    
    // LIMPIAR
    private void limpiarFormulario() {

        tabla.clearSelection();

        txtNombre.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtEdad.setText("");
        comboCuota.setSelectedIndex(0);
        txtNombre.requestFocusInWindow();
    }

    
    //ACTUALIZAR EL NUMERO DE SOCIOS
    private void actualizarNumeroSocios() {
    	
      lblNumeroSocios.setText(
                "Número de socios: " + modelo.getRowCount());
    }

    
    private void mostrarAviso(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Revisa los datos",
                JOptionPane.WARNING_MESSAGE);
    }     
    
    //Obtengo los socios de la tabla para despues pasarlo a la ventana 2  
    public ArrayList<String> ObtenerSocios(){
    	socios = new ArrayList<>();
    	for (int i = 0; i < tabla.getRowCount(); i++) {
    		String nombre = modelo.getValueAt(i, 0).toString();
            String apellidos = modelo.getValueAt(i, 1).toString();
            socios.add(nombre + " " + apellidos);
		}
    	return socios;
    }
    
}