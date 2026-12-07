package App;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class Ventana1 extends JPanel {

    JLabel lblNombre;
    JLabel lblApellidos;
    JLabel lblTelefono;
    JLabel lblEdad;
    JLabel lblCuota;
    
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

    
    public Ventana1() {
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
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

        c.gridx = 0;
        add(btnAlta, c);
        c.gridx = 1;
        add(btnModificar, c);
        c.gridx = 2;
        add(btnEliminar, c);

        // TABLA
        String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"};
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);

        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 4;
        c.weightx = 1;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        add(new JScrollPane(tabla), c);
    }
}