package ejemplo3;

import javax.swing.*;

public class Main {

    static void main() {
//        SwingUtilities.invokeLater(new Runnable() {
//            @Override
//            public void run() {
//                new Ventana();
//            }
//        });

        SwingUtilities.invokeLater(()-> new Ventana()  );

    }
}
