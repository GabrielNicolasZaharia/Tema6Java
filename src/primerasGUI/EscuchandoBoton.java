package primerasGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EscuchandoBoton implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent ae) {
        //JOptionPane.showMessageDialog(null,"Has pinchado en el boton " + ae.getActionCommand());
        new Ventana2();
    }
}
