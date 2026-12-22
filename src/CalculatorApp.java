import java.awt.GridLayout;
import javax.swing.*;

public final class CalculatorApp {
    private CalculatorApp() { }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Calculator"); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
            JTextField left = new JTextField(), right = new JTextField();
            JComboBox<Character> operation = new JComboBox<>(new Character[]{'+','-','*','/'});
            JLabel result = new JLabel("Result: —"); JButton calculate = new JButton("Calculate");
            panel.add(new JLabel("Left")); panel.add(left); panel.add(new JLabel("Operation")); panel.add(operation);
            panel.add(new JLabel("Right")); panel.add(right); panel.add(calculate); panel.add(result);
            calculate.addActionListener(event -> {
                try { result.setText("Result: " + Calculator.calculate(Double.parseDouble(left.getText()), Double.parseDouble(right.getText()), operation.getItemAt(operation.getSelectedIndex()))); }
                catch (RuntimeException error) { JOptionPane.showMessageDialog(frame, error.getMessage(), "Input error", JOptionPane.ERROR_MESSAGE); }
            });
            frame.setContentPane(panel); frame.pack(); frame.setLocationByPlatform(true); frame.setVisible(true);
        });
    }
}
