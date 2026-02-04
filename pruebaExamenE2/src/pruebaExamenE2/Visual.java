package pruebaExamenE2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import javax.swing.JTextArea;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Visual {

	private JFrame frame;
	private JTextField textFieldPalabra;
	private JTextField textFieldTraduccion;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	HashMap<String, String> traduccion = new HashMap<>();
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Visual window = new Visual();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Visual() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 477, 372);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblPalabra = new JLabel("Palabra:");
		lblPalabra.setBounds(54, 35, 60, 17);
		frame.getContentPane().add(lblPalabra);

		JLabel lblTraduccin = new JLabel("Traducción:");
		lblTraduccin.setBounds(54, 76, 79, 17);
		frame.getContentPane().add(lblTraduccin);

		textFieldPalabra = new JTextField();
		textFieldPalabra.setBounds(146, 33, 114, 21);
		frame.getContentPane().add(textFieldPalabra);
		textFieldPalabra.setColumns(10);

		textFieldTraduccion = new JTextField();
		textFieldTraduccion.setBounds(146, 74, 114, 21);
		frame.getContentPane().add(textFieldTraduccion);
		textFieldTraduccion.setColumns(10);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				String palabras = textFieldPalabra.getText();
				String traducciones = textFieldTraduccion.getText();
				traduccion.put(palabras, traducciones);
			}
		});
		btnGuardar.setBounds(94, 116, 105, 27);
		frame.getContentPane().add(btnGuardar);

		JTextArea textArea = new JTextArea();
		textArea.setBounds(301, 35, 141, 176);
		frame.getContentPane().add(textArea);
// SDRFGSRG
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textArea.setText("");
				for (String palabra: traduccion.keySet()) {
					String traduccionPalabra = traduccion.get(palabra);
					textArea.append(palabra + " -> " + traduccionPalabra + "\n");
				}
			}
		});
		btnActualizar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
			}
		});
		btnActualizar.setBounds(322, 223, 105, 27);
		frame.getContentPane().add(btnActualizar);
		
		JLabel txtpalabraTraducida = new JLabel("");
		txtpalabraTraducida.setBounds(139, 304, 60, 17);
		frame.getContentPane().add(txtpalabraTraducida);


		JLabel lblBuscarPalabra = new JLabel("Palabra:");
		lblBuscarPalabra.setBounds(33, 236, 100, 17);
		frame.getContentPane().add(lblBuscarPalabra);

		textField = new JTextField();
		textField.setBounds(94, 234, 127, 21);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				String palabraParaTraducir= textField.getText();
				String palabraTraducida= traduccion.get(palabraParaTraducir);
				
				if (palabraParaTraducir !=null) {
					txtpalabraTraducida.setText(palabraTraducida);
				}else;
			}
		});
		btnBuscar.setBounds(65, 265, 105, 27);
		frame.getContentPane().add(btnBuscar);

		JLabel lblLaPalabraEs = new JLabel("La palabra es:");
		lblLaPalabraEs.setBounds(33, 304, 93, 17);
		frame.getContentPane().add(lblLaPalabraEs);

	}
}
