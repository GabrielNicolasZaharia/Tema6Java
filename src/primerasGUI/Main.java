package primerasGUI;

import javax.swing.*;
import java.awt.*;

public class Main {

    static void main() {

        JFrame marco = new JFrame("Mi primera GUI");
        marco.setSize(300,200);
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblMensaje = new JLabel("Elige quien eres");
        marco.add(lblMensaje);
        marco.setLayout(new FlowLayout());
        JButton miBoton1 = new JButton("CocheArsenii");
        miBoton1.addActionListener(new EscuchandoBoton());
        JButton miBoton2 = new JButton("MotoFran");
        miBoton2.addActionListener(new EscuchandoBoton());
        JButton miBoton3 = new JButton("Mendma");
        miBoton3.addActionListener(new EscuchandoBoton());
        JButton miBoton4 = new JButton("Dave");
        miBoton4.addActionListener(new EscuchandoBoton());
        JButton miBoton5 = new JButton("MariTLOU2");
        miBoton5.addActionListener(new EscuchandoBoton());
        JButton miBoton = new JButton("Pincha aqui!");

        miBoton.addActionListener(new EscuchandoBoton());
        //marco.add(miBoton);
        marco.add(miBoton1);
        marco.add(miBoton2);
        marco.add(miBoton3);
        marco.add(miBoton4);
        marco.add(miBoton5);

        marco.setVisible(true);














//        String nombre = JOptionPane.showInputDialog("Como te llamas?");
//
//        JOptionPane.showMessageDialog(null, "Hola " + nombre + "!!");
//
//        int edad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos años tienes?"));
//
//        if(edad < 18){
//            JOptionPane.showMessageDialog(null, "Eres menor de edad");
//        }else{
//            JOptionPane.showMessageDialog(null,"Eres ya un adulto mayorcito");
//        }




    }
}
