package ejemplo3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;

public class Ventana extends JFrame {

    public Ventana(){

        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JLabel lblNombre = new JLabel("Como te llamas?");

       JButton btnFormal = new JButton("Formal");
       JButton btnInformal = new JButton("Informal");

       JTextField txtfNombre = new JTextField(10);


       btnFormal.addActionListener(new ActionListener() {

           public void actionPerformed(ActionEvent e) {
               JOptionPane.showMessageDialog(null, "Buenos dias estimad@ " + txtfNombre.getText());
           }
       });

        btnInformal.addActionListener((ae) -> JOptionPane.showMessageDialog(null, "Que paso " + txtfNombre.getText() + " como estas tt " ));


       add(lblNombre);
       add(txtfNombre);
       add(btnFormal);
       add(btnInformal);

        pack();
        setVisible(true);

    }




}
