package ejemplo2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana extends JFrame {

    public Ventana(){

        setSize(200,100);
        setLayout(new FlowLayout());
        JLabel lblNombre = new JLabel("Como te llamas?");
        add(lblNombre);

        JTextField txtfNombre = new JTextField(10);
        add(txtfNombre);

        JButton btnSaludador = new JButton("Saluda");
        btnSaludador.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent ae){
                JOptionPane.showMessageDialog(null, "Hey " + txtfNombre.getText());
            }
        });
        add(btnSaludador);

        setVisible(true);

    }
}
