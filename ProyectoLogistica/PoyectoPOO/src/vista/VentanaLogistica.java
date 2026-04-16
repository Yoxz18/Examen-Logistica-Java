package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import modelo.*; // Importamos nuestras clases de lógica

public class VentanaLogistica extends JFrame {
    // Componentes de la interfaz
    private JTextField txtCodigo, txtCliente, txtPeso, txtDistancia;
    private JComboBox<String> cbTipo;
    private JButton btnGuardar, btnCancelar;
    private JTable tablaEnvios;
    private DefaultTableModel modeloTabla;
    
    // Lista para almacenar los envíos (Cumple con: Utilizar colecciones genéricas)
    private ArrayList<Envio> listaEnvios = new ArrayList<>();

    public VentanaLogistica() {
        setTitle("Operador Logístico - UDEA"); 
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 1. Panel de Formulario (Arriba)
        JPanel panelForm = new JPanel(new GridLayout(5, 2));
        panelForm.add(new JLabel("Código:"));
        txtCodigo = new JTextField(); panelForm.add(txtCodigo);
        
        panelForm.add(new JLabel("Tipo:"));
        cbTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});
        panelForm.add(cbTipo);

        panelForm.add(new JLabel("Cliente:"));
        txtCliente = new JTextField(); panelForm.add(txtCliente);

        panelForm.add(new JLabel("Peso (Kg):"));
        txtPeso = new JTextField(); panelForm.add(txtPeso);

        panelForm.add(new JLabel("Distancia (Km):"));
        txtDistancia = new JTextField(); panelForm.add(txtDistancia);

        // 2. Panel de Botones
        JPanel panelBotones = new JPanel();
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        // 3. Tabla (Centro) [cite: 38, 39, 40, 41, 42, 43]
        String[] columnas = {"Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEnvios = new JTable(modeloTabla);

        // Agregar todo al JFrame
        add(panelForm, BorderLayout.NORTH);
        add(new JScrollPane(tablaEnvios), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Aquí irán los eventos de los botones...
        // Dentro del constructor VentanaLogistica()
        btnGuardar.addActionListener(e -> {
    try {
        // 1. Capturar datos de la interfaz
        String codigo = txtCodigo.getText();
        String cliente = txtCliente.getText();
        double peso = Double.parseDouble(txtPeso.getText());
        double distancia = Double.parseDouble(txtDistancia.getText());
        String tipo = (String) cbTipo.getSelectedItem();

        Envio nuevoEnvio = null;

        // 2. Aplicar Polimorfismo (instanciamos el hijo, pero lo guardamos en el padre)
        if (tipo.equals("Terrestre")) {
            nuevoEnvio = new EnvioTerrestre(codigo, cliente, peso, distancia);
        } else if (tipo.equals("Aéreo")) {
            nuevoEnvio = new EnvioAereo(codigo, cliente, peso, distancia);
        } else if (tipo.equals("Marítimo")) {
            nuevoEnvio = new EnvioMaritimo(codigo, cliente, peso, distancia);
        }

        if (nuevoEnvio != null) {
            // Guardar en nuestra lista genérica
            listaEnvios.add(nuevoEnvio);

            // 3. Agregar a la tabla (Aquí ocurre la magia del polimorfismo)
            modeloTabla.addRow(new Object[]{
                tipo,
                nuevoEnvio.getCodigo(),
                nuevoEnvio.getCliente(),
                nuevoEnvio.getPeso(),
                nuevoEnvio.getDistancia(),
                nuevoEnvio.calcularTarifa() // Llama al método según el tipo real del objeto
            });

            limpiarCampos();
        }
        
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Por favor ingrese valores numéricos válidos en Peso y Distancia.");
    }
});
    }
    private void limpiarCampos() {
    txtCodigo.setText("");
    txtCliente.setText("");
    txtPeso.setText("");
    txtDistancia.setText("");
    cbTipo.setSelectedIndex(0);
    txtCodigo.requestFocus();
}
}