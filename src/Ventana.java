import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel Principal;
    private JTabbedPane tabbedPane1;
    private JList lstTaller;
    private JButton btnOrdenarID;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarPorCilindraje;
    private Taller miTaller = new Taller();


    public void llenarJList(){
        DefaultListModel dlm  =new DefaultListModel<>();
        for (Motocicleta motocicleta : miTaller.getMotocicletas()){
            dlm.addElement(motocicleta);
        }
        lstTaller.setModel(dlm);
    }


    public Ventana() {
        llenarJList();
        btnOrdenarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarID();
                llenarJList();
            }
        });


        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarPrecio();
                llenarJList();
            }
        });
        btnOrdenarPorCilindraje.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarCilindraje();
                llenarJList();
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
