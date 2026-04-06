import javax.swing.*;

public class Ejercicio1_2 extends JFrame {

    public Ejercicio1_2() {
        setTitle("Ejercicio 1.2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField inputField = new JTextField(10);
        JButton submitButton = new JButton("calcular");
        JLabel resultLabel = new JLabel("tu edad el proximo año sera: ");

        submitButton.addActionListener(e -> {
            try {
                int edad = Integer.parseInt(inputField.getText());
                int proximaedad = edad + 1; 
                resultLabel.setText("su edad el año proxio sera:: " + proximaedad);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Entrada inválida. Introduce una edad válido.");
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("ingrese tu edad: "));
        panel.add(inputField);
        panel.add(submitButton);
        panel.add(resultLabel);

        add(panel);
        setSize(600, 100);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Ejercicio1_2 ejercicio = new Ejercicio1_2();
            ejercicio.setVisible(true);
        });
    }
}