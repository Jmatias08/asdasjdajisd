import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VistaPrincipal extends JFrame {
    protected ControladorContenido controlador;
    protected Usuario usuarioActivo;

    private JButton btnAgregar, btnVer, btnEliminar, btnReporte;
    private JTextArea areaTexto;

    public VistaPrincipal(ControladorContenido controlador, Usuario usuarioActivo) {
        this.controlador = controlador;
        this.usuarioActivo = usuarioActivo;

        setTitle("CMS - Sistema de Contenidos");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior con botones
        JPanel panelBotones = new JPanel();
        btnAgregar = new JButton("Agregar Contenido");
        btnVer = new JButton("Ver Contenidos");
        btnEliminar = new JButton("Eliminar Contenido");
        btnReporte = new JButton("Generar Reporte");
        panelBotones.add(btnAgregar);
        panelBotones.add(btnVer);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnReporte);

        // Área de texto
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);

        add(panelBotones, BorderLayout.NORTH);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        setVisible(true);
    }
}
